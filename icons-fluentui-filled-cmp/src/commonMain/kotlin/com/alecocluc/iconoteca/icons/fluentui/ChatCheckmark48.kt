package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatCheckmark48: ImageVector
    get() {
        if (_ChatCheckmark48 != null) {
            return _ChatCheckmark48!!
        }
        _ChatCheckmark48 = ImageVector.Builder(
            name = "ChatCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, -9.53f, 37.59f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(20f, 20f, 0f, false, true, 24f, 4f)
                close()
                moveToRelative(8.63f, 13.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineTo(20.75f, 27.73f)
                lineToRelative(-3.62f, -3.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.49f, 0.5f, 1.28f, 0.5f, 1.77f, 0f)
                lineToRelative(11f, -11f)
                curveToRelative(0.48f, -0.48f, 0.48f, -1.27f, 0f, -1.76f)
                close()
            }
        }.build()
        return _ChatCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark48: ImageVector? = null
