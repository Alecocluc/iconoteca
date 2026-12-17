package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatHelp16: ImageVector
    get() {
        if (_ChatHelp16 != null) {
            return _ChatHelp16!!
        }
        _ChatHelp16 = ImageVector.Builder(
            name = "ChatHelp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, -3.54f, 13.04f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 9.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(8f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                curveToRelative(0f, 0.26f, -0.06f, 0.4f, -0.14f, 0.51f)
                curveToRelative(-0.1f, 0.15f, -0.23f, 0.26f, -0.46f, 0.47f)
                arcToRelative(2.77f, 2.77f, 0f, false, false, -0.9f, 2.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.49f, 0.08f, -0.8f, 0.19f, -1.02f)
                curveToRelative(0.1f, -0.21f, 0.24f, -0.37f, 0.4f, -0.53f)
                curveToRelative(0.16f, -0.15f, 0.4f, -0.36f, 0.58f, -0.61f)
                arcTo(2f, 2f, 0f, false, false, 8f, 4f)
                close()
            }
        }.build()
        return _ChatHelp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp16: ImageVector? = null
