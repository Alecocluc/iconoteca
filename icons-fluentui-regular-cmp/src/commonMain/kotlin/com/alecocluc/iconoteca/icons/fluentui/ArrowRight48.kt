package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight48: ImageVector
    get() {
        if (_ArrowRight48 != null) {
            return _ArrowRight48!!
        }
        _ArrowRight48 = ImageVector.Builder(
            name = "ArrowRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(37.7f)
                lineToRelative(-12.83f, -12.6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.8f)
                lineTo(41.6f, 23.1f)
                lineToRelative(0.03f, 0.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.04f, 1.8f)
                lineTo(26.63f, 39.64f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.78f)
                lineTo(37.7f, 25.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 25.25f, 4f, 24.69f, 4f, 24f)
                close()
            }
        }.build()
        return _ArrowRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight48: ImageVector? = null
