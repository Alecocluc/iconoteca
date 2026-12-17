package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Lightbulb16: ImageVector
    get() {
        if (_Lightbulb16 != null) {
            return _Lightbulb16!!
        }
        _Lightbulb16 = ImageVector.Builder(
            name = "Lightbulb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6.5f)
                arcTo(3.5f, 3.5f, 0f, true, true, 10.45f, 9f)
                curveToRelative(-0.19f, 0.19f, -0.36f, 0.43f, -0.44f, 0.73f)
                lineTo(9.66f, 11f)
                horizontalLineTo(6.34f)
                lineToRelative(-0.35f, -1.27f)
                curveToRelative(-0.08f, -0.3f, -0.25f, -0.54f, -0.44f, -0.73f)
                arcTo(3.49f, 3.49f, 0f, false, true, 4.5f, 6.5f)
                close()
                moveTo(6.6f, 12f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-0.18f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0.37f)
                horizontalLineTo(7.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.37f)
                lineTo(6.61f, 12f)
                close()
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.16f, 7.7f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.2f, 0.19f, 0.3f)
                lineToRelative(0.79f, 2.9f)
                curveToRelative(0.17f, 0.65f, 0.77f, 1.1f, 1.44f, 1.1f)
                horizontalLineToRelative(1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.44f, -1.1f)
                lineToRelative(0.8f, -2.9f)
                curveToRelative(0.02f, -0.1f, 0.08f, -0.2f, 0.18f, -0.3f)
                arcTo(4.49f, 4.49f, 0f, false, false, 8f, 2f)
                close()
            }
        }.build()
        return _Lightbulb16!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb16: ImageVector? = null
