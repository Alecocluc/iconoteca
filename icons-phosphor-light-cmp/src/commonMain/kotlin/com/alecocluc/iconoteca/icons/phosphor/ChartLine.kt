package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartLine: ImageVector
    get() {
        if (_ChartLine != null) {
            return _ChartLine!!
        }
        _ChartLine = ImageVector.Builder(
            name = "ChartLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(98.78f)
                lineToRelative(54.05f, -47.3f)
                arcToRelative(6f, 6f, 0f, false, true, 7.55f, -0.28f)
                lineToRelative(60.11f, 45.08f)
                lineToRelative(60.34f, -52.8f)
                arcToRelative(6f, 6f, 0f, false, true, 7.9f, 9f)
                lineToRelative(-64f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -7.55f, 0.28f)
                lineTo(96.29f, 111.72f)
                lineTo(38f, 162.72f)
                verticalLineTo(202f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
            }
        }.build()
        return _ChartLine!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLine: ImageVector? = null
