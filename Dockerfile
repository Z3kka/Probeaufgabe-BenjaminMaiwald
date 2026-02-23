FROM ubuntu:latest
LABEL authors="benjaminmaiwald"

ENTRYPOINT ["top", "-b"]