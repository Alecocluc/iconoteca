package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleMinus20: ImageVector
    get() {
        if (_ChatMultipleMinus20 != null) {
            return _ChatMultipleMinus20!!
        }
        _ChatMultipleMinus20 = ImageVector.Builder(
            name = "ChatMultipleMinus20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.04f, 8.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 3.72f, 5.88f)
                lineToRelative(-2.49f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, -1.33f)
                lineToRelative(0.8f, -2.08f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -0.83f, -3.17f)
                close()
                moveTo(5.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(6f, 10f)
                arcToRelative(6.49f, 6.49f, 0f, false, true, -4.93f, -2.26f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 1.76f, 0.26f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 5.67f, 0.4f)
                lineToRelative(0.18f, -0.09f)
                lineToRelative(2.86f, 0.8f)
                lineToRelative(-0.97f, -2.53f)
                lineToRelative(0.13f, -0.21f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -0.16f, -5.98f)
                curveToRelative(-0.01f, -0.6f, -0.1f, -1.2f, -0.24f, -1.76f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 1.38f, 8.04f)
                lineToRelative(0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.21f, 1.32f)
                lineToRelative(-2.49f, -0.7f)
                curveToRelative(-0.84f, 0.4f, -1.79f, 0.63f, -2.78f, 0.63f)
                close()
            }
        }.build()
        return _ChatMultipleMinus20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleMinus20: ImageVector? = null
