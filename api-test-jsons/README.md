# API test JSONs

Use estes arquivos no Swagger, Postman ou Insomnia.

Base URL:

```text
http://localhost:8080
```

Rotas CRUD:

```text
GET    /api/{resource}
GET    /api/{resource}/{id}
POST   /api/{resource}
PUT    /api/{resource}/{id}
DELETE /api/{resource}/{id}
```

Ordem sugerida para testar com menos erros de IDs:

1. `client.json` em `POST /api/clients`
2. `client-department.json` em `POST /api/client-departments`
3. `work-area-facility-platform.json` em `POST /api/work-area-facility-platforms`
4. `company-details.json` em `POST /api/company-details`
5. `address.json` em `POST /api/addresses`
6. `position.json` em `POST /api/positions`
7. `paid-time.json` em `POST /api/paid-times`
8. `travel-reservation.json` em `POST /api/travel-reservations`
9. `work-status-code.json` em `POST /api/work-status-codes`
10. `employee.json` em `POST /api/employees`
11. `accommodation.json` em `POST /api/accommodations`
12. `project-create-with-employees.json` em `POST /api/projects`
13. `shift-calendar.json` em `POST /api/shift-calendars`

Para atualizar um projeto com empregados:

```text
PUT /api/projects/{id}
```

Use `project-update-employees.json`.

Observacao: nos exemplos, os IDs sao `1`. Troca pelos IDs reais retornados pelo banco.
