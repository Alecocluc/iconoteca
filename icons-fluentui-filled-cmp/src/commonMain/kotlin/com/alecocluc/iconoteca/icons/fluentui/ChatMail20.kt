package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMail20: ImageVector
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
                moveTo(2f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 3f, 5.2f)
                lineToRelative(-2.34f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.6f)
                lineToRelative(0.71f, -2.5f)
                arcTo(5.98f, 5.98f, 0f, false, true, 2f, 7f)
                close()
                moveToRelative(4.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.28f, 14.95f)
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
