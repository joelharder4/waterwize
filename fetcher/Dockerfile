# Use an official Python runtime as a parent image
FROM python:3.10-slim

# Set the working directory in the container
WORKDIR /usr/app/

RUN apt-get update && apt-get -y install dos2unix cron && apt-get clean

COPY . .

# Install all python dependencies
RUN pip install -r requirements.txt

COPY waterwize-cron /etc/cron.d/waterwize-cron

# Give execution rights on the cron job
RUN chmod 0644 /etc/cron.d/waterwize-cron \
    # Apply cron job
    && dos2unix /etc/cron.d/waterwize-cron && crontab /etc/cron.d/waterwize-cron \
    # Create a log file to store the output from the cron job
    && touch /var/log/cron.log

EXPOSE 8000

# Run the main script
CMD ["sh","-c","cron && python3 -u main.py & tail -f /var/log/cron.log"]
