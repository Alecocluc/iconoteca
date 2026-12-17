package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRewind16: ImageVector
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
                moveToRelative(-3.76f, 3.44f)
                lineTo(10.9f, 9f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, -1.2f, -0.46f)
                lineToRelative(-0.01f, -0.02f)
                lineToRelative(-1.7f, 0.91f)
                lineToRelative(-5f, -2.69f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.06f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, 0f, -1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8.73f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -0.28f, -0.2f)
                lineToRelative(-0.72f, -0.6f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
        }.build()
        return _MailRewind16!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind16: ImageVector? = null
