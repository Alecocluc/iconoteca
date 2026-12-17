package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailRewind16: ImageVector
    get() {
        if (_MailRewind16 != null) {
            return _MailRewind16!!
        }
        _MailRewind16 = ImageVector.Builder(
            name = "MailRewind16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                verticalLineTo(5.8f)
                lineToRelative(2.36f, 1.97f)
                arcTo(1f, 1f, 0f, false, false, 16f, 7f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, -0.77f)
                lineTo(12f, 3.2f)
                verticalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, -0.77f)
                lineToRelative(-3f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.54f)
                lineToRelative(3f, 2.5f)
                arcTo(1f, 1f, 0f, false, false, 12f, 7f)
                close()
                moveToRelative(0.72f, 1.03f)
                lineToRelative(0.23f, -0.13f)
                lineToRelative(0.77f, 0.64f)
                lineToRelative(0.28f, 0.2f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(10.9f, 9f)
                curveToRelative(0.72f, 0.03f, 1.43f, -0.34f, 1.8f, -0.97f)
                close()
                moveTo(4f, 4f)
                horizontalLineToRelative(2.06f)
                arcToRelative(2f, 2f, 0f, false, false, 0.66f, 2.04f)
                lineTo(9.7f, 8.52f)
                lineTo(8f, 9.43f)
                lineTo(2f, 6.2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _MailRewind16!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind16: ImageVector? = null
