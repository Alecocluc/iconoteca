package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread16: ImageVector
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
                moveTo(13.64f, 5.4f)
                arcTo(2f, 2f, 0f, true, false, 11.06f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, 2.58f, 2.4f)
                close()
                moveTo(4f, 3f)
                horizontalLineToRelative(6.04f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, 1.9f, 3.3f)
                lineTo(8f, 8.44f)
                lineTo(2f, 5.2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(10f, 3.34f)
                lineToRelative(-5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 6.34f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.34f)
                close()
            }
        }.build()
        return _MailUnread16!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread16: ImageVector? = null
