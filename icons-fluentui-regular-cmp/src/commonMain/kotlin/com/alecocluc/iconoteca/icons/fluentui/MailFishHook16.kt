package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook16: ImageVector
    get() {
        if (_MailFishHook16 != null) {
            return _MailFishHook16!!
        }
        _MailFishHook16 = ImageVector.Builder(
            name = "MailFishHook16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(2f, 1f)
                arcTo(2f, 2f, 0f, false, true, 10f, 4.94f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.85f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.35f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(4.94f)
                arcTo(2f, 2f, 0f, true, true, 11.5f, 3f)
                close()
                moveToRelative(-5f, 0f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.54f)
                curveToRelative(-0.3f, 0.18f, -0.65f, 0.32f, -1f, 0.41f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(0.43f, -0.23f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.45f, -0.9f)
                lineTo(8f, 8.43f)
                lineTo(3f, 5.74f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.67f)
                arcToRelative(3f, 3f, 0f, false, true, -0.17f, -1f)
                close()
            }
        }.build()
        return _MailFishHook16!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook16: ImageVector? = null
