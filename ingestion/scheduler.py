import schedule
import time
from espn_client import run_ingestion

if __name__ == "__main__":
    run_ingestion()
    schedule.every(1).hours.do(run_ingestion)
    print("Scheduler running...")
    while True:
        schedule.run_pending()
        time.sleep(60)
