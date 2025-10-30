import React, { useEffect, useState } from 'react';
import { initRUM, getRUM } from '@yourcompany/rum-sdk';

export default function App() {
  const [initialized, setInitialized] = useState(false);

  useEffect(() => {
    try {
      initRUM({
        collectorUrl: 'http://localhost:8080/collect',
        appName: 'react-rum-app',
        appVersion: '1.0.0',
        environment: 'dev'
      });
      setInitialized(true);
      // Send a sample page_view event
      getRUM().trackEvent('page_view', { page: 'Home' });
    } catch (e) {
      console.error('RUM init failed', e);
    }
  }, []);

  const sendLog = () => {
    getRUM().log('hello from react app', 'info');
  };

  const sendMetric = () => {
    getRUM().trackMetric('custom_metric_demo', Math.random() * 100, { unit: 'ms' });
  };

  const sendEvent = () => {
    getRUM().trackEvent('button_click', { button: 'demo' });
  };

  return (
    <div style={{ fontFamily: 'system-ui', padding: 24 }}>
      <h1>React RUM Demo</h1>
      <p>Status: {initialized ? 'RUM initialized' : 'Initializing...'}</p>
      <div style={{ display: 'flex', gap: 12 }}>
        <button onClick={sendLog}>Send Log</button>
        <button onClick={sendMetric}>Send Metric</button>
        <button onClick={sendEvent}>Send Event</button>
      </div>
      <p style={{ marginTop: 16 }}>Backend collector expected at http://localhost:8080/collect</p>
    </div>
  );
}


