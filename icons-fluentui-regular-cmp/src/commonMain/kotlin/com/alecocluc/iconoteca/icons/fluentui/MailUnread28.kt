package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread28: ImageVector
    get() {
        if (_MailUnread28 != null) {
            return _MailUnread28!!
        }
        _MailUnread28 = ImageVector.Builder(
            name = "MailUnread28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 8.66f)
                arcTo(3.5f, 3.5f, 0f, true, false, 20.04f, 5f)
                verticalLineToRelative(0.01f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, 0.1f, 1.49f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25f, 8.66f)
                close()
                moveTo(6.25f, 5f)
                horizontalLineToRelative(12.27f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 0.08f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.96f)
                lineToRelative(9.5f, 4.94f)
                lineToRelative(7.68f, -4f)
                arcToRelative(4.99f, 4.99f, 0f, false, false, 3.32f, 0.12f)
                verticalLineToRelative(9.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 19.75f)
                verticalLineTo(8.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 5f)
                close()
                moveToRelative(17.25f, 5.9f)
                lineToRelative(-9.15f, 4.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 0.04f)
                lineToRelative(-0.12f, -0.04f)
                lineTo(4.5f, 10.9f)
                verticalLineToRelative(8.85f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(10.9f)
                close()
            }
        }.build()
        return _MailUnread28!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread28: ImageVector? = null
