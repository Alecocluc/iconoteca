package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAllUnread20: ImageVector
    get() {
        if (_MailAllUnread20 != null) {
            return _MailAllUnread20!!
        }
        _MailAllUnread20 = ImageVector.Builder(
            name = "MailAllUnread20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-3.16f, -4f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.48f, 2.22f)
                lineTo(9f, 8.92f)
                lineToRelative(3.26f, -1.73f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.34f, 3f)
                close()
                moveToRelative(1.97f, 4.8f)
                lineTo(9.25f, 9.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(2f, 6.37f)
                verticalLineToRelative(6.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7.66f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, -2.7f, 0.13f)
                close()
                moveTo(6.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _MailAllUnread20!!
    }

@Suppress("ObjectPropertyName")
private var _MailAllUnread20: ImageVector? = null
