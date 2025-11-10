import type { IHttpClient, IHttpClientConfig, IHttpRequestOptions } from '@/types';
import { isApiError } from '@/types';

/**
 * HTTP Client Implementation
 * Type-safe wrapper around fetch API
 */
export class HttpClient implements IHttpClient {
  private baseURL: string;
  private timeout: number;
  private defaultHeaders: Record<string, string>;

  constructor(config: IHttpClientConfig) {
    this.baseURL = config.baseURL;
    this.timeout = config.timeout || 30000;
    this.defaultHeaders = {
      'Content-Type': 'application/json',
      ...config.headers
    };
  }

  /**
   * Build complete URL
   */
  private buildURL(url: string): string {
    if (url.startsWith('http')) {
      return url;
    }
    const baseURL = this.baseURL.endsWith('/') ? this.baseURL.slice(0, -1) : this.baseURL;
    const path = url.startsWith('/') ? url : `/${url}`;
    return `${baseURL}${path}`;
  }

  /**
   * Merge headers
   */
  private mergeHeaders(headers?: Record<string, string>): Record<string, string> {
    return {
      ...this.defaultHeaders,
      ...headers
    };
  }

  /**
   * Create abort signal with timeout
   */
  private createAbortSignal(customSignal?: AbortSignal): AbortSignal {
    if (customSignal) {
      return customSignal;
    }

    const controller = new AbortController();
    setTimeout(() => controller.abort(), this.timeout);
    return controller.signal;
  }

  /**
   * Handle HTTP response
   */
  private async handleResponse<T>(response: Response): Promise<T> {
    const contentType = response.headers.get('content-type');
    const isJson = contentType?.includes('application/json');

    if (!response.ok) {
      const errorBody = isJson ? await response.json() : await response.text();
      
      if (isApiError(errorBody)) {
        throw new Error(errorBody.error.message);
      }

      throw new Error(
        typeof errorBody === 'string'
          ? errorBody
          : `HTTP Error ${response.status}: ${response.statusText}`
      );
    }

    // Handle 204 No Content
    if (response.status === 204) {
      return undefined as T;
    }

    return isJson ? await response.json() : (await response.text() as T);
  }

  /**
   * Make HTTP request
   */
  private async request<T>(
    url: string,
    options: IHttpRequestOptions
  ): Promise<T> {
    const fullURL = this.buildURL(url);
    const headers = this.mergeHeaders(options.headers);
    const signal = this.createAbortSignal(options.signal);

    try {
      const response = await fetch(fullURL, {
        method: options.method,
        headers,
        body: options.body ? JSON.stringify(options.body) : undefined,
        signal
      });

      return await this.handleResponse<T>(response);
    } catch (error) {
      if (error instanceof Error) {
        if (error.name === 'AbortError') {
          throw new Error('Request timeout');
        }
        throw error;
      }
      throw new Error('An unknown error occurred');
    }
  }

  /**
   * GET request
   */
  async get<T>(url: string, options?: Partial<IHttpRequestOptions>): Promise<T> {
    return this.request<T>(url, {
      method: 'GET',
      ...options
    });
  }

  /**
   * POST request
   */
  async post<T>(
    url: string,
    data: unknown,
    options?: Partial<IHttpRequestOptions>
  ): Promise<T> {
    return this.request<T>(url, {
      method: 'POST',
      body: data,
      ...options
    });
  }

  /**
   * PUT request
   */
  async put<T>(
    url: string,
    data: unknown,
    options?: Partial<IHttpRequestOptions>
  ): Promise<T> {
    return this.request<T>(url, {
      method: 'PUT',
      body: data,
      ...options
    });
  }

  /**
   * DELETE request
   */
  async delete<T>(url: string, options?: Partial<IHttpRequestOptions>): Promise<T> {
    return this.request<T>(url, {
      method: 'DELETE',
      ...options
    });
  }

  /**
   * PATCH request
   */
  async patch<T>(
    url: string,
    data: unknown,
    options?: Partial<IHttpRequestOptions>
  ): Promise<T> {
    return this.request<T>(url, {
      method: 'PATCH',
      body: data,
      ...options
    });
  }
}

/**
 * Create HTTP Client instance
 */
export function createHttpClient(config: IHttpClientConfig): IHttpClient {
  return new HttpClient(config);
}
