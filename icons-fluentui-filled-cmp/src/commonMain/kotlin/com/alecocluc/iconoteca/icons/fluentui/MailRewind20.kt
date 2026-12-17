package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRewind20: ImageVector
    get() {
        if (_MailRewind20 != null) {
            return _MailRewind20!!
        }
        _MailRewind20 = ImageVector.Builder(
            name = "MailRewind20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                verticalLineTo(6.8f)
                lineToRelative(2.36f, 1.97f)
                arcTo(1f, 1f, 0f, false, false, 20f, 8f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, -0.77f)
                lineTo(16f, 4.2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, -0.77f)
                lineToRelative(-3f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.54f)
                lineToRelative(3f, 2.5f)
                arcTo(1f, 1f, 0f, false, false, 16f, 8f)
                close()
                moveToRelative(0.84f, 0.8f)
                arcToRelative(2f, 2f, 0f, false, true, -2.85f, 0.93f)
                lineToRelative(-3.74f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(2f, 7.37f)
                verticalLineToRelative(7.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.73f)
                curveToRelative(-0.1f, -0.05f, -0.2f, -0.12f, -0.28f, -0.2f)
                lineToRelative(-0.88f, -0.73f)
                close()
                moveTo(4.5f, 4f)
                horizontalLineToRelative(6.18f)
                arcToRelative(2f, 2f, 0f, false, false, 0.04f, 3.04f)
                lineToRelative(2.43f, 2.02f)
                lineTo(10f, 10.92f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                close()
            }
        }.build()
        return _MailRewind20!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind20: ImageVector? = null
