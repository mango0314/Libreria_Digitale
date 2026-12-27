# 📚 Biblioteca Digitale – Web Application

Applicazione web per la gestione di una biblioteca (catalogo, autori, prestiti, recensioni), sviluppata in gruppo per l'esame di **Programmazione Web e Mobile** (Università Mediterranea di Reggio Calabria).

Il progetto nasce come web app in **Java + JDBC con pattern MVC/DAO** ed è stata evoluta in un'architettura basata su **Hibernate (ORM)** e **Struts 2**.

## 🛠️ Stack tecnologico

| Livello | Tecnologie |
|---|---|
| Linguaggio | Java |
| IDE | Eclipse |
| Web framework | Struts 2 |
| Persistenza | Hibernate ORM  |
| Database | MySQL 8.x (InnoDB, utf8mb4) |
| Pattern | MVC, DAO, Singleton, Factory |
| Server | Apache Tomcat (TODO: versione) |
| Build | TODO (Maven / Dynamic Web Project) |
| Client mobile | Android (repository separato) |

## ✨ Funzionalità

- Autenticazione utenti con ruolo **segretario** / utente , gestita tramite Interceptor dedicato
- Catalogo libri con ricerca per titolo, autore, categoria, lingua ed editore
- Scheda libro: descrizione, ISBN, pagine, data di pubblicazione, disponibilità
- Gestione **prestiti** (data inizio, scadenza, restituzione, stato)
- **Recensioni** con voto in stelle e testo
- Gestione anagrafica di autori, editori, categorie, lingue (area segretario)
- TODO: aggiungere/rimuovere in base a quanto realmente implementato

## 📱 Client mobile

L'app Android che consuma i dati della biblioteca è in un repository separato:
👉 **[Biblioteca Digitale – Android](https://github.com/mango0314/Progetto_PWM_Android)**

Il client comunica con il backend tramite richieste HTTP asincrone e risposte in formato JSON.

## 🎓 Competenze acquisite

- Progettazione di un database relazionale normalizzato e *ORM-friendly*
- Interrogazione del DB sfruttando HQL, per query meno verbose e che riducono le join esplicite
- Mapping oggetto-relazionale con Hibernate (relazioni 1-N, N-M, chiavi composte)
- Sviluppo web MVC con Struts 2 (action, interceptor, validazione, login)
- Applicazione del pattern DAO, Factory e separazione delle responsabilità
- Refactoring di un'applicazione esistente verso framework enterprise
- Gestione di sessioni e ruoli utente

## 🔭 Sviluppi futuri

- Hashing delle password (es. BCrypt)
- Aggiungere funzionalità disponibili per l'app Android

## 👤 Autori

- **Andrea Marengo** – Ingegneria informatica e dei sistemi per le telecomunicazioni, Università Mediterranea di Reggio Calabria
- **Marco Serranò** – Ingegneria informatica e dei sistemi per le telecomunicazioni, Università Mediterranea di Reggio Calabria


