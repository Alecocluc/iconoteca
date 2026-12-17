package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailUnread32: ImageVector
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
                moveTo(27f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(6.5f, 5f)
                horizontalLineToRelative(15.38f)
                curveToRelative(-0.13f, 0.32f, -0.23f, 0.65f, -0.29f, 1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 9.5f)
                verticalLineToRelative(0.7f)
                lineToRelative(13f, 7.23f)
                lineToRelative(9.33f, -5.19f)
                curveToRelative(0.5f, 0.16f, 1.04f, 0.25f, 1.6f, 0.26f)
                lineToRelative(-10.69f, 5.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(3f, 11.35f)
                verticalLineTo(22.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(12.13f)
                curveToRelative(0.35f, -0.14f, 0.69f, -0.32f, 1f, -0.52f)
                verticalLineTo(22.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailUnread32!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread32: ImageVector? = null
