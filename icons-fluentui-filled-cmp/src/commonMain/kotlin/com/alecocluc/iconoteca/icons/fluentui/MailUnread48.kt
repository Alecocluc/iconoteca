package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread48: ImageVector
    get() {
        if (_MailUnread48 != null) {
            return _MailUnread48!!
        }
        _MailUnread48 = ImageVector.Builder(
            name = "MailUnread48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, 16f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveTo(10.25f, 9f)
                horizontalLineToRelative(23f)
                arcToRelative(8.02f, 8.02f, 0f, false, false, 3.08f, 8.5f)
                lineTo(24f, 24.33f)
                lineTo(5.02f, 13.8f)
                arcTo(5.25f, 5.25f, 0f, false, true, 10.25f, 9f)
                close()
                moveTo(24.6f, 27.35f)
                lineTo(40f, 18.94f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, 3f, -0.2f)
                verticalLineToRelative(15.01f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-27.5f)
                arcTo(5.25f, 5.25f, 0f, false, true, 5f, 33.75f)
                verticalLineTo(17.3f)
                lineToRelative(18.4f, 10.05f)
                lineToRelative(0.13f, 0.06f)
                curveToRelative(0.34f, 0.14f, 0.74f, 0.12f, 1.07f, -0.06f)
                close()
            }
        }.build()
        return _MailUnread48!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread48: ImageVector? = null
