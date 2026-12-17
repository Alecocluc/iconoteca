package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailCopy20: ImageVector
    get() {
        if (_MailCopy20 != null) {
            return _MailCopy20!!
        }
        _MailCopy20 = ImageVector.Builder(
            name = "MailCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12.5f)
                verticalLineTo(6.37f)
                lineToRelative(6.75f, 3.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineTo(18f, 6.37f)
                verticalLineToRelative(6.13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 12.5f)
                close()
                moveToRelative(0.02f, -7.28f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.48f, 2.22f)
                lineTo(11f, 8.92f)
                lineToRelative(-6.98f, -3.7f)
                close()
                moveTo(13.5f, 17f)
                curveToRelative(0.82f, 0f, 1.54f, -0.4f, 2f, -1f)
                horizontalLineToRelative(-9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-7f)
                curveToRelative(-0.6f, 0.46f, -1f, 1.18f, -1f, 2f)
                verticalLineToRelative(5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _MailCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy20: ImageVector? = null
