package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread32: ImageVector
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
                moveToRelative(-5.5f, -4f)
                curveToRelative(0f, 2.73f, 1.99f, 5f, 4.6f, 5.43f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(15.1f)
                curveToRelative(-0.07f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                close()
                moveTo(2f, 11.59f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(11.59f)
                lineToRelative(-0.53f, 0.29f)
                lineToRelative(-13f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-13.02f, -7f)
                lineToRelative(-0.51f, -0.3f)
                close()
            }
        }.build()
        return _MailUnread32!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread32: ImageVector? = null
