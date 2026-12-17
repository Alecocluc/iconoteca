package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin20: ImageVector
    get() {
        if (_Pin20 != null) {
            return _Pin20!!
        }
        _Pin20 = ImageVector.Builder(
            name = "Pin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.12f, 3.14f)
                arcToRelative(2f, 2f, 0f, false, true, 3.2f, -0.52f)
                lineToRelative(4.06f, 4.05f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 3.2f)
                lineToRelative(-3.46f, 1.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.72f, 0.78f)
                lineTo(11.25f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 0.33f)
                lineTo(7f, 13.7f)
                lineTo(3.7f, 17f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.7f)
                lineTo(6.3f, 13f)
                lineToRelative(-2.62f, -2.61f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, -1.64f)
                lineTo(7.6f, 7.32f)
                curveToRelative(0.34f, -0.14f, 0.62f, -0.4f, 0.78f, -0.72f)
                lineToRelative(1.73f, -3.46f)
                close()
                moveToRelative(2.5f, 0.18f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, 0.26f)
                lineTo(9.29f, 7.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.31f, 1.2f)
                lineTo(4.39f, 9.69f)
                lineToRelative(5.93f, 5.93f)
                lineToRelative(1.43f, -3.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.2f, -1.3f)
                lineToRelative(3.46f, -1.74f)
                arcToRelative(1f, 1f, 0f, false, false, 0.26f, -1.6f)
                lineToRelative(-4.05f, -4.06f)
                close()
            }
        }.build()
        return _Pin20!!
    }

@Suppress("ObjectPropertyName")
private var _Pin20: ImageVector? = null
