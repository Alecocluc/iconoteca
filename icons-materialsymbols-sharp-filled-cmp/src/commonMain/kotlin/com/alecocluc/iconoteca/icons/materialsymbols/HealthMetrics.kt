package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HealthMetrics: ImageVector
    get() {
        if (_HealthMetrics != null) {
            return _HealthMetrics!!
        }
        _HealthMetrics = ImageVector.Builder(
            name = "HealthMetrics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 880f)
                lineTo(280f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 510f)
                lineTo(344f, 510f)
                lineTo(435f, 644f)
                lineTo(460f, 644f)
                lineTo(530f, 427f)
                lineTo(586f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 680f)
                lineTo(680f, 680f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(432f, 533f)
                lineTo(376f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 450f)
                lineTo(618f, 450f)
                lineTo(527f, 315f)
                lineTo(501f, 315f)
                lineTo(432f, 533f)
                close()
            }
        }.build()
        return _HealthMetrics!!
    }

@Suppress("ObjectPropertyName")
private var _HealthMetrics: ImageVector? = null
