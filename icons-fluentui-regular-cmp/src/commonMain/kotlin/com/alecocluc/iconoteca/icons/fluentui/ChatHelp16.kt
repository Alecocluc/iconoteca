package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatHelp16: ImageVector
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
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.07f, 9.2f)
                curveToRelative(0.08f, 0.13f, 0.1f, 0.29f, 0.05f, 0.43f)
                lineToRelative(-0.69f, 2.08f)
                lineToRelative(2.08f, -0.7f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.42f, 0.06f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                close()
                moveToRelative(0f, 8.5f)
                arcTo(0.75f, 0.75f, 0f, true, true, 8f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(8f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 1.67f, 3.09f)
                curveToRelative(-0.17f, 0.25f, -0.42f, 0.46f, -0.57f, 0.6f)
                curveToRelative(-0.17f, 0.17f, -0.31f, 0.33f, -0.41f, 0.54f)
                curveToRelative(-0.1f, 0.22f, -0.19f, 0.53f, -0.19f, 1.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.6f, 0.1f, -1.07f, 0.28f, -1.45f)
                curveToRelative(0.18f, -0.37f, 0.42f, -0.62f, 0.62f, -0.82f)
                curveToRelative(0.23f, -0.21f, 0.35f, -0.32f, 0.46f, -0.47f)
                arcTo(0.83f, 0.83f, 0f, false, false, 9f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _ChatHelp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp16: ImageVector? = null
