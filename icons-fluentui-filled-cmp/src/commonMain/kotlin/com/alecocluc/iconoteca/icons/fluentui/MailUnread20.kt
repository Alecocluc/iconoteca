package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread20: ImageVector
    get() {
        if (_MailUnread20 != null) {
            return _MailUnread20!!
        }
        _MailUnread20 = ImageVector.Builder(
            name = "MailUnread20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-13f, -3f)
                horizontalLineToRelative(9.54f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.72f, 3.53f)
                lineTo(10f, 9.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                close()
                moveToRelative(5.75f, 7.93f)
                lineTo(17f, 6.96f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(6.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineTo(6.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                close()
            }
        }.build()
        return _MailUnread20!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread20: ImageVector? = null
