import { initializeFaro, Faro } from '@grafana/faro-web-sdk';
import type { LogLevel } from '@grafana/faro-core';
import { onCLS, onFID, onLCP, onINP, onTTFB } from 'web-vitals';

export interface CustomRUMConfig {
  collectorUrl: string;
  appName: string;
  appVersion: string;
  environment?: string;
  apiKey?: string;
}

export class CustomRUMSDK {
  private faro: Faro;

  constructor(config: CustomRUMConfig) {
    this.faro = initializeFaro({
      url: config.collectorUrl,
      apiKey: config.apiKey,
      app: {
        name: config.appName,
        version: config.appVersion,
        environment: config.environment || 'production'
      },
      batching: {
        enabled: true,
        sendTimeout: 5000,
        itemLimit: 50
      }
    });

    this.initializeWebVitals();
  }

  private initializeWebVitals() {
    onLCP(metric => {
      this.faro.api.pushMeasurement({
        type: 'web_vitals_lcp',
        values: { value: metric.value, rating: this.getRating(metric.rating) }
      });
    });
    onFID(metric => {
      this.faro.api.pushMeasurement({
        type: 'web_vitals_fid',
        values: { value: metric.value, rating: this.getRating(metric.rating) }
      });
    });
    onCLS(metric => {
      this.faro.api.pushMeasurement({
        type: 'web_vitals_cls',
        values: { value: metric.value, rating: this.getRating(metric.rating) }
      });
    });
    onINP(metric => {
      this.faro.api.pushMeasurement({
        type: 'web_vitals_inp',
        values: { value: metric.value, rating: this.getRating(metric.rating) }
      });
    });
    onTTFB(metric => {
      this.faro.api.pushMeasurement({
        type: 'web_vitals_ttfb',
        values: { value: metric.value, rating: this.getRating(metric.rating) }
      });
    });
  }

  private getRating(rating: string): number {
    const ratings: Record<string, number> = { 'good': 1, 'needs-improvement': 2, 'poor': 3 };
    return ratings[rating] ?? 0;
  }

  trackEvent(eventName: string, properties?: Record<string, any>) {
    this.faro.api.pushEvent(eventName, properties);
  }

  log(message: string, level: LogLevel = 'info' as LogLevel) {
    this.faro.api.pushLog([message], { level });
  }

  trackMetric(metricName: string, value: number, context?: Record<string, any>) {
    this.faro.api.pushMeasurement({ type: metricName, values: { value }, context });
  }

  setUser(userId: string, email?: string, username?: string) {
    this.faro.api.setUser({ id: userId, email, username });
  }
}

let rumInstance: CustomRUMSDK | null = null;
export function initRUM(config: CustomRUMConfig): CustomRUMSDK {
  if (!rumInstance) {
    rumInstance = new CustomRUMSDK(config);
  }
  return rumInstance;
}

export function getRUM(): CustomRUMSDK {
  if (!rumInstance) {
    throw new Error('RUM SDK not initialized. Call initRUM first.');
  }
  return rumInstance;
}


