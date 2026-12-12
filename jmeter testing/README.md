# JMeter test plans

From this directory, load the local properties file when launching either plan.

```powershell
jmeter -q jmeter-secrets.properties -t trail.jmx
jmeter -q jmeter-secrets.properties -t Trial2.jmx
```

Create `jmeter-secrets.properties`  locally using these keys and fill in your authorized test values.

```properties
trail.login.body={"username":"","password":"","channelID":""}
trail.client.id=
trail.account.query.username=
trail.account.argument.value=
Trial2.login.body={"username":"","password":"","channelID":""}
Trial2.client.id=
```

Enter each login body as valid JSON on a single line. Preserve the channel ID's JSON type and escape any literal backslashes for Java properties. Use the URL-encoded username for the query property if it contains reserved characters.

Store any exported HTML report in `jmeter-report/` and use the `.jtl` extension for saved results so Git ignores them.
