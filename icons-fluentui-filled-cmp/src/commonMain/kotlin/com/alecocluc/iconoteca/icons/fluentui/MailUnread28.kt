package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailUnread28: ImageVector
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
                moveTo(23.97f, 8.97f)
                arcTo(3.5f, 3.5f, 0f, true, false, 20.04f, 5f)
                verticalLineToRelative(0.01f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.94f, 3.96f)
                close()
                moveTo(18.52f, 5f)
                horizontalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 8.26f)
                verticalLineToRelative(0.18f)
                lineToRelative(11f, 5.72f)
                lineToRelative(7.68f, -4f)
                arcTo(5f, 5f, 0f, false, true, 18.52f, 5f)
                close()
                moveToRelative(-4.17f, 10.67f)
                lineToRelative(10.1f, -5.26f)
                curveToRelative(0.19f, -0.04f, 0.37f, -0.08f, 0.55f, -0.14f)
                verticalLineToRelative(9.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 19.75f)
                verticalLineToRelative(-9.63f)
                lineToRelative(10.65f, 5.55f)
                curveToRelative(0.22f, 0.1f, 0.48f, 0.1f, 0.7f, 0f)
                close()
            }
        }.build()
        return _MailUnread28!!
    }

@Suppress("ObjectPropertyName")
private var _MailUnread28: ImageVector? = null
