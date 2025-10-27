# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY requirements.txt .
# Install mysql-connector-python and cron
RUN pip install -r requirements.txt && apt-get update && apt-get -y install cron

# Copy the Python script and the cron job file into the container
COPY script.py .


# These next lines set up a cron job to
# run the script every 24 hours.
# not necessary for testing but useful
# for deployment.

COPY todo-cron /etc/cron.d/todo-cron

# Give execution rights on the cron job, apply the cron job, and create a log file in one layer
RUN chmod 0644 /etc/cron.d/todo-cron && \
    crontab /etc/cron.d/todo-cron && \
    touch /var/log/cron.log

# Run the command on container startup
COPY start.sh /usr/app/start.sh
RUN chmod +x /usr/app/start.sh

# Use exec form for CMD to run the startup script
CMD ["/bin/bash", "/usr/app/start.sh"]