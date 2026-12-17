package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread32: ImageVector
    get() {
        if (_MailUnread32 != null) {
            return _MailUnread32!!
        }
        _MailUnread32 = ImageVector.Builder(
            name = "MailUnread32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(6.5f, 5f)
                horizontalLineToRelative(15.1f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, 0f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                lineToRelative(10.1f, -5.43f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, 3.9f, -0.82f)
                verticalLineTo(22.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
                moveTo(4f, 12.67f)
                verticalLineToRelative(9.83f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9.83f)
                lineToRelative(-11.53f, 6.21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(4f, 12.68f)
                close()
            }
        }.build()
        return _MailUnread32!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread32: ImageVector? = null
