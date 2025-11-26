{{- define "mysql.name" -}}
{{ .Chart.Name }}
{{- end }}

{{- define "mysql.fullname" -}}
{{ printf "%s-%s" (include "mysql.name" .) .Release.Name }}
{{- end }}
