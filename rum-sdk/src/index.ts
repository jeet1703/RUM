export * from './custom-faro-wrapper';

// React helpers (optional usage)
import { useEffect } from 'react';
import { getRUM } from './custom-faro-wrapper';
import type { LogLevel } from '@grafana/faro-core';

export function useRUMPageView(pageName: string) {
  useEffect(() => {
    getRUM().trackEvent('page_view', { page: pageName });
  }, [pageName]);
}

export function useRUMError() {
  useEffect(() => {
    const handleError = (event: ErrorEvent) => {
      getRUM().log(`Error: ${event.message} at ${event.filename}:${event.lineno}`, 'error' as LogLevel);
    };
    window.addEventListener('error', handleError);
    return () => window.removeEventListener('error', handleError);
  }, []);
}


