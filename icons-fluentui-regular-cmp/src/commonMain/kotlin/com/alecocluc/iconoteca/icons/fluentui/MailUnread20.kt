package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread20: ImageVector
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
                moveTo(18f, 5.95f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1f, -4.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1f, 4.9f)
                close()
                moveTo(4.5f, 3f)
                horizontalLineToRelative(9.54f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(5.75f, -3.39f)
                curveToRelative(0.38f, 0.22f, 0.8f, 0.37f, 1.25f, 0.43f)
                lineToRelative(-6.75f, 3.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 6.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.96f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(6.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                close()
            }
        }.build()
        return _MailUnread20!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread20: ImageVector? = null
