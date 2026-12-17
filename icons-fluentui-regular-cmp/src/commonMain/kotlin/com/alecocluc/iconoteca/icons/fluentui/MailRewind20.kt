package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailRewind20: ImageVector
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
                moveToRelative(-2.28f, 1.54f)
                lineToRelative(0.27f, 0.19f)
                lineToRelative(-3.74f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineTo(3f, 7.96f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8.94f)
                lineToRelative(0.72f, 0.6f)
                lineToRelative(0.28f, 0.2f)
                verticalLineToRelative(4.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(6.18f)
                curveToRelative(-0.32f, 0.28f, -0.52f, 0.63f, -0.62f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(7f, 4.12f)
                lineToRelative(3.15f, -1.86f)
                lineToRelative(0.57f, 0.48f)
                close()
            }
        }.build()
        return _MailRewind20!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind20: ImageVector? = null
