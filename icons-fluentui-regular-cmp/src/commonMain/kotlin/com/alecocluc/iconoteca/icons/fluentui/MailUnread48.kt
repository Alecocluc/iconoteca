package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailUnread48: ImageVector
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
                moveTo(43f, 15.58f)
                arcToRelative(5f, 5f, 0f, true, false, -4f, -9.16f)
                arcToRelative(5f, 5f, 0f, false, false, 4f, 9.16f)
                close()
                moveTo(10.25f, 9f)
                horizontalLineToRelative(23.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.25f, 2.5f)
                horizontalLineTo(10.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(1.25f)
                lineTo(24f, 24.57f)
                lineToRelative(13.07f, -7.18f)
                curveToRelative(0.95f, 0.59f, 2.05f, 0.97f, 3.22f, 1.08f)
                lineTo(24.6f, 27.1f)
                curveToRelative(-0.33f, 0.18f, -0.73f, 0.2f, -1.07f, 0.06f)
                lineToRelative(-0.13f, -0.06f)
                lineToRelative(-15.9f, -8.75f)
                verticalLineToRelative(15.4f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineTo(18.48f)
                arcToRelative(7.6f, 7.6f, 0f, false, false, 2.5f, -0.25f)
                verticalLineToRelative(15.52f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-27.5f)
                arcTo(5.25f, 5.25f, 0f, false, true, 5f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveTo(5f, 11.35f, 7.35f, 9f, 10.25f, 9f)
                close()
            }
        }.build()
        return _MailUnread48!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread48: ImageVector? = null
