# GitHub Publishing Guide

I cannot push directly to your GitHub account from here because I do not have your GitHub authentication. Use the steps below to publish it under `https://github.com/awtf1997`.

## Option A — Publish as one clean portfolio repo

1. Create a new public GitHub repository named:

```text
springboot-upwork-portfolio
```

2. In PowerShell, from the extracted folder:

```powershell
git init
git add .
git commit -m "Add Spring Boot Upwork portfolio projects"
git branch -M main
git remote add origin https://github.com/awtf1997/springboot-upwork-portfolio.git
git push -u origin main
```

3. Pin the repo on your GitHub profile.

## Option B — Publish as 3 separate repos

Create these repositories:

```text
secure-transaction-ledger-api
deployment-risk-score-api
ops-automation-api
```

Then push each project folder separately.

## GitHub profile README

To show a profile README at the top of your GitHub profile, create a public repository named exactly:

```text
awtf1997
```

Then copy `github-profile-readme/README.md` into that repository as the main `README.md`.
