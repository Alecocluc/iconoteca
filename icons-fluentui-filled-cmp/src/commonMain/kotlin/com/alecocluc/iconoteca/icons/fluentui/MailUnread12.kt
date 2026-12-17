package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread12: ImageVector
    get() {
        if (_MailUnread12 != null) {
            return _MailUnread12!!
        }
        _MailUnread12 = ImageVector.Builder(
            name = "MailUnread12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(3.5f, 3f)
                horizontalLineToRelative(4.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0.6f, 1.98f)
                lineTo(6f, 5.95f)
                lineTo(2.04f, 4.17f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 3f)
                close()
                moveToRelative(2.7f, 3.96f)
                lineTo(9.44f, 5.5f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, 0.56f, -0.06f)
                verticalLineTo(7.5f)
                curveTo(10f, 8.33f, 9.33f, 9f, 8.5f, 9f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 7.5f)
                verticalLineTo(5.25f)
                lineToRelative(3.8f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0f)
                close()
            }
        }.build()
        return _MailUnread12!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread12: ImageVector? = null
