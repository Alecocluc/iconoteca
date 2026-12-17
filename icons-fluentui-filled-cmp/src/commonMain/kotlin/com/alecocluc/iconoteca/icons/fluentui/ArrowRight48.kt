package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight48: ImageVector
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
                moveTo(3.75f, 24f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(31.84f)
                lineToRelative(-12.4f, -12.18f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.11f, -2.14f)
                lineToRelative(15f, 14.75f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.04f, 2.14f)
                lineTo(26.8f, 39.82f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.1f, -2.14f)
                lineTo(37.09f, 25.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _ArrowRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight48: ImageVector? = null
