package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Question: ImageVector
    get() {
        if (_Question != null) {
            return _Question!!
        }
        _Question = ImageVector.Builder(
            name = "Question",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 168f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 192f)
                close()
                moveToRelative(8f, -48.72f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                curveToRelative(13.23f, 0f, 24f, -9f, 24f, -20f)
                reflectiveCurveToRelative(-10.77f, -20f, -24f, -20f)
                reflectiveCurveToRelative(-24f, 9f, -24f, 20f)
                verticalLineToRelative(4f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -19.85f, 17.94f, -36f, 40f, -36f)
                reflectiveCurveToRelative(40f, 16.15f, 40f, 36f)
                curveTo(168f, 125.38f, 154.24f, 139.93f, 136f, 143.28f)
                close()
            }
        }.build()
        return _Question!!
    }

@Suppress("ObjectPropertyName")
private var _Question: ImageVector? = null
