package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HealthMetrics: ImageVector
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
                lineTo(80f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(680f, 680f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(140f, 450f)
                lineTo(376f, 450f)
                lineTo(432f, 533f)
                lineTo(501f, 315f)
                lineTo(527f, 315f)
                lineTo(618f, 450f)
                lineTo(820f, 450f)
                lineTo(820f, 340f)
                lineTo(620f, 340f)
                lineTo(620f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 450f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 510f)
                lineTo(586f, 510f)
                lineTo(530f, 427f)
                lineTo(460f, 644f)
                lineTo(435f, 644f)
                lineTo(344f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 620f)
                lineTo(340f, 620f)
                lineTo(340f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HealthMetrics!!
    }

@Suppress("ObjectPropertyName")
private var _HealthMetrics: ImageVector? = null
