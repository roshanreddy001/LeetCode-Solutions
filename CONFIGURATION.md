# LeetCode AutoSync — Repository Configuration

This repository is managed automatically by **LeetCode AutoSync** (Manifest V3 cross-browser extension).

## Folder Architecture
Every DSA category contains three difficulty subfolders, and each solved problem gets its own folder with a visual `README.md` and the exact submitted code file:
```text
<Topic>/
├── Easy/
│   └── 0001-two-sum/
│       ├── README.md
│       └── 0001-two-sum.py
├── Medium/
└── Hard/
```

## Current Sync Policy
- **Auto-Sync Accepted Solutions**: `true`
- **Folder Naming Style**: `title`
- **Versioning Policy**: `overwrite`
- **Commit Message Template**: `[{difficulty}] {number}. {title} ({topic}) - {language}`
- **Header Metadata Comments**: `false`
- **Auto-Update README Dashboard**: `true`

## Security Guarantees
- Only accepted LeetCode submissions are synchronized.
- Fine-grained GitHub Personal Access Tokens are stored locally in browser extension storage and never committed to this repository.
