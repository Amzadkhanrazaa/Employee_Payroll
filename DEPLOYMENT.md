# Deployment Guide (Free domain + HTTPS/TLS)

This project is now prepared to run on **any Linux server** using Docker Compose.

## What this setup gives you

- Hosts the app + PostgreSQL + reverse proxy on one server.
- Uses a **free domain** via DuckDNS (`*.duckdns.org`).
- Automatically provisions and renews **Let's Encrypt SSL/TLS** certificates with Caddy.

---

## 1) Host it on a server

You can use any server where ports **80** and **443** are open, for example:

- Oracle Cloud Always Free VM
- AWS/GCP/Azure free trial VM
- Any Ubuntu VPS

### Install prerequisites on the server

```bash
sudo apt update
sudo apt install -y docker.io docker-compose-plugin git
sudo systemctl enable --now docker
```

### Clone and prepare environment

```bash
git clone <your-repo-url>
cd Employee_Payroll
cp .env.example .env
```

Edit `.env` with your real values.

---

## 2) Get a free domain name (DuckDNS)

1. Open [https://www.duckdns.org](https://www.duckdns.org) and sign in.
2. Create a subdomain (example: `payrolldemo.duckdns.org`).
3. Point it to your server public IP.
4. Put that domain in `.env`:

```env
DOMAIN=payrolldemo.duckdns.org
EMAIL=you@example.com
```

---

## 3) Apply SSL/TLS

This is automatic via Caddy + Let's Encrypt.

Run the stack:

```bash
docker compose up -d --build
```

Check status:

```bash
docker compose ps
docker compose logs caddy --tail=100
```

Once DNS is propagated and ports 80/443 are reachable, Caddy issues certificates automatically.

Your API will be available at:

- `https://<your-domain>/employees`

---

## Useful operations

### Restart after updates

```bash
git pull
docker compose up -d --build
```

### Stop services

```bash
docker compose down
```

### View app logs

```bash
docker compose logs app -f
```

---

## Notes

- The app reads DB and server configuration from environment variables in `application.properties`.
- Use strong secrets in `.env` (especially `POSTGRES_PASSWORD`).
- Do not commit your real `.env` file.
