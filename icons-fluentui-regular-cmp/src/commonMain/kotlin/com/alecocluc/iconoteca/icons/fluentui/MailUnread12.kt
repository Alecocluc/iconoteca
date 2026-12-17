package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread12: ImageVector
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
                moveTo(10f, 4.37f)
                arcToRelative(1f, 1f, 0f, true, false, -1.02f, -0.02f)
                arcToRelative(1f, 1f, 0f, false, false, 1.01f, 0.02f)
                close()
                moveTo(3.5f, 3f)
                horizontalLineToRelative(4.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.17f)
                lineToRelative(3f, 1.29f)
                lineToRelative(2.2f, -0.94f)
                arcToRelative(2f, 2f, 0f, false, false, 1.8f, 0.42f)
                verticalLineTo(7.5f)
                curveTo(10f, 8.33f, 9.33f, 9f, 8.5f, 9f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 7.5f)
                verticalLineToRelative(-3f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                close()
                moveTo(3f, 5.76f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(5.76f)
                lineToRelative(-2.8f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0f)
                lineTo(3f, 5.76f)
                close()
            }
        }.build()
        return _MailUnread12!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread12: ImageVector? = null
