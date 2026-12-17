package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread16: ImageVector
    get() {
        if (_MailUnread16 != null) {
            return _MailUnread16!!
        }
        _MailUnread16 = ImageVector.Builder(
            name = "MailUnread16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5.23f)
                arcTo(2f, 2f, 0f, true, false, 11.06f, 3f)
                arcTo(2f, 2f, 0f, false, false, 14f, 5.23f)
                close()
                moveTo(4f, 3f)
                horizontalLineToRelative(6.04f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.74f)
                lineToRelative(5f, 2.7f)
                lineToRelative(3.94f, -2.13f)
                arcToRelative(3f, 3f, 0f, false, false, 2.06f, 0.02f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(3f, 6.88f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.88f)
                lineTo(8.24f, 9.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(3f, 6.88f)
                close()
            }
        }.build()
        return _MailUnread16!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread16: ImageVector? = null
