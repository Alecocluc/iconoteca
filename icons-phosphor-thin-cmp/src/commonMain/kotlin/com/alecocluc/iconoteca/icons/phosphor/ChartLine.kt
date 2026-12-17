package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartLine: ImageVector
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
                moveTo(228f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(151.19f)
                lineTo(93.37f, 101f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, -0.19f)
                lineToRelative(61.41f, 46.05f)
                lineTo(221.37f, 93f)
                arcToRelative(4f, 4f, 0f, false, true, 5.26f, 6f)
                lineToRelative(-64f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -5f, 0.19f)
                lineToRelative(-61.41f, -46f)
                lineTo(36f, 161.81f)
                verticalLineTo(204f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 208f)
                close()
            }
        }.build()
        return _ChartLine!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLine: ImageVector? = null
