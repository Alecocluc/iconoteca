package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread24: ImageVector
    get() {
        if (_MailUnread24 != null) {
            return _MailUnread24!!
        }
        _MailUnread24 = ImageVector.Builder(
            name = "MailUnread24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(11.36f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 1.9f, 4.75f)
                lineTo(12f, 12.15f)
                lineTo(2.02f, 6.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                close()
                moveToRelative(7.1f, 9.66f)
                lineToRelative(8.03f, -4.2f)
                arcTo(4.54f, 4.54f, 0f, false, false, 22f, 9.39f)
                verticalLineToRelative(7.36f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                close()
            }
        }.build()
        return _MailUnread24!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread24: ImageVector? = null
