package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMail20: ImageVector
    get() {
        if (_ChatMail20 != null) {
            return _ChatMail20!!
        }
        _ChatMail20 = ImageVector.Builder(
            name = "ChatMail20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(0.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.27f, 8.87f)
                lineToRelative(-0.71f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.6f)
                lineTo(5f, 12.2f)
                arcTo(6f, 6f, 0f, true, false, 8f, 1f)
                close()
                moveTo(3f, 7f)
                arcToRelative(5f, 5f, 0f, true, true, 2.33f, 4.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.06f)
                lineToRelative(-1.66f, 0.56f)
                lineToRelative(0.51f, -1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, -0.39f)
                arcTo(4.97f, 4.97f, 0f, false, true, 3f, 7f)
                close()
                moveToRelative(9.28f, 7.95f)
                lineToRelative(-2.4f, -1.2f)
                curveToRelative(0.43f, -0.13f, 0.86f, -0.29f, 1.26f, -0.5f)
                lineToRelative(1.36f, 0.7f)
                lineToRelative(4.5f, -2.26f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.67f)
                curveToRelative(0.15f, -0.32f, 0.28f, -0.65f, 0.38f, -1f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2.07f)
                curveToRelative(0.33f, 0.05f, 0.66f, 0.07f, 1f, 0.07f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3.2f)
                lineToRelative(-4.28f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0f)
                close()
            }
        }.build()
        return _ChatMail20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMail20: ImageVector? = null
