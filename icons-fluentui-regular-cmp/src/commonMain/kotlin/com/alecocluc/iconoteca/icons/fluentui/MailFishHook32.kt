package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook32: ImageVector
    get() {
        if (_MailFishHook32 != null) {
            return _MailFishHook32!!
        }
        _MailFishHook32 = ImageVector.Builder(
            name = "MailFishHook32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(24.5f, 6f)
                arcTo(3.5f, 3.5f, 0f, false, true, 22f, 9.36f)
                verticalLineToRelative(3.14f)
                arcToRelative(3f, 3f, 0f, false, false, 5.96f, 0.5f)
                horizontalLineTo(26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -1.7f)
                lineToRelative(3f, -3f)
                arcTo(1f, 1f, 0f, false, true, 30f, 9f)
                verticalLineToRelative(3.5f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                verticalLineTo(9.36f)
                arcTo(3.5f, 3.5f, 0f, true, true, 24.5f, 6f)
                close()
                moveTo(30f, 16.65f)
                arcToRelative(6.53f, 6.53f, 0f, false, true, -2f, 1.62f)
                verticalLineToRelative(4.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 22.5f)
                verticalLineToRelative(-9.83f)
                lineToRelative(11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineToRelative(3.72f, -2f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, -1.1f, -1.68f)
                lineTo(16f, 16.86f)
                lineTo(4f, 10.4f)
                verticalLineToRelative(-0.9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 7f)
                horizontalLineToRelative(9.6f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-5.85f)
                close()
            }
        }.build()
        return _MailFishHook32!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook32: ImageVector? = null
