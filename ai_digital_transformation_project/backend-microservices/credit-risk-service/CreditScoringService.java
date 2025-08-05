
@Service
public class CreditScoringService {
    @Autowired
    private RestTemplate restTemplate;

    public String getCreditRiskScore(UserProfile profile) {
        String lambdaUrl = "https://<api-gateway>/prod/score";
        Map<String, Object> payload = new HashMap<>();
        payload.put("age", profile.getAge());
        payload.put("income", profile.getIncome());
        payload.put("loan_amount", profile.getLoanAmount());
        payload.put("credit_score", profile.getCreditScore());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(lambdaUrl, entity, String.class);
        return response.getBody();
    }
}
