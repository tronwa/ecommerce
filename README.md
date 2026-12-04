# ecommerce
## Hensikt
Hensiktem med prosjektet er å implementere [alibous](https://www.youtube.com/watch?v=jdeSV0GRvwI)
prosjekt som et sett med mikrotjenester, et for hvert domene i det domenedrevne designet. Hver 
av mikrotjenestene skal implementeres i kotlin med Spring Boot. 
- product
- customer
- order 
- billing
- notification

I tillegg kommer det en frontend-app. Den implementeres i vue

Prosjektet skal benytte axon for hendelseshåndtering, og rabbit mq som meldingsformidler. Autentiserins 
skal skje via keycloak, og applikasjonen skal kjøre i kubernetes med helm-charts for konfigurasjon. 

Hvert av prosjektene skal ha sin egen readme som definerer scope og løsninger, og spesielle 
implementasjonsdetaljer. 

- [customer](customer/README.md)
