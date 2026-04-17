function fn() {
  var config = {
    baseUrl: 'https://api.demoblaze.com',
    contentType: 'application/json',
    maxRetries: 2,
    connectTimeout: 5000,
    readTimeout: 10000
  };
  
  // Logging
  karate.log('Karate Configuration Loaded');
  karate.log('Base URL: ' + config.baseUrl);
  
  return config;
}
