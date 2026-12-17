package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark20: ImageVector
    get() {
        if (_ChatCheckmark20 != null) {
            return _ChatCheckmark20!!
        }
        _ChatCheckmark20 = ImageVector.Builder(
            name = "ChatCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, -3.61f, 15.14f)
                lineToRelative(-0.12f, -0.06f)
                lineToRelative(-3.65f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.44f)
                verticalLineToRelative(-0.08f)
                lineToRelative(0.01f, -0.08f)
                lineToRelative(0.91f, -3.64f)
                lineToRelative(-0.06f, -0.12f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -0.83f, -2.9f)
                lineToRelative(-0.02f, -0.37f)
                lineTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, false, false, -6.1f, 10.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, 0.28f)
                lineToRelative(-0.02f, 0.1f)
                lineToRelative(-0.75f, 3.01f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.19f, -0.01f)
                lineToRelative(0.09f, 0.02f)
                lineToRelative(0.09f, 0.04f)
                arcTo(7f, 7f, 0f, true, false, 10f, 3f)
                close()
                moveToRelative(2.65f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(9f, 11.29f)
                lineToRelative(3.65f, -3.64f)
                close()
            }
        }.build()
        return _ChatCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark20: ImageVector? = null
