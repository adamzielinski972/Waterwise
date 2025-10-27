#!/bin/bash
python script.py &
cron
tail -f /var/log/cron.log
