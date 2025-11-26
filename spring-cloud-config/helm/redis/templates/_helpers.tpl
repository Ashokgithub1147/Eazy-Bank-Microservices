{{- define "redis.name" -}}
{{ .Chart.Name }}
{{- end }}

{{- define "redis.fullname" -}}
{{ .Release.Name }}-{{ .Chart.Name }}
{{- end }}
