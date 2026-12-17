package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailRewind32: ImageVector
    get() {
        if (_MailRewind32 != null) {
            return _MailRewind32!!
        }
        _MailRewind32 = ImageVector.Builder(
            name = "MailRewind32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.4f, 1.21f)
                curveTo(24.06f, 0.7f, 25f, 1.2f, 25f, 2.1f)
                verticalLineToRelative(3.44f)
                lineToRelative(5.4f, -4.32f)
                curveTo(31.08f, 0.7f, 32f, 1.2f, 32f, 2.1f)
                verticalLineToRelative(9.82f)
                curveToRelative(0f, 0.9f, -0.93f, 1.4f, -1.6f, 0.88f)
                lineTo(25f, 8.47f)
                verticalLineToRelative(3.44f)
                curveToRelative(0f, 0.9f, -0.94f, 1.4f, -1.6f, 0.88f)
                lineToRelative(-5.89f, -4.7f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, 0f, -2.19f)
                lineToRelative(5.89f, -4.69f)
                close()
                moveTo(16.28f, 5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8.21f)
                curveToRelative(-0.18f, -0.09f, -0.36f, -0.2f, -0.53f, -0.33f)
                lineToRelative(-0.47f, -0.38f)
                verticalLineToRelative(8.92f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 22.5f)
                verticalLineTo(11.35f)
                lineToRelative(12.76f, 7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(7.2f, -4f)
                arcToRelative(2.46f, 2.46f, 0f, false, true, -0.98f, -0.48f)
                lineToRelative(-0.09f, -0.07f)
                lineTo(16f, 17.43f)
                lineTo(3f, 10.2f)
                verticalLineTo(9.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(9.17f)
                curveToRelative(0.13f, -0.36f, 0.34f, -0.7f, 0.61f, -1f)
                close()
            }
        }.build()
        return _MailRewind32!!
    }

@Suppress("ObjectPropertyName")
private var _MailRewind32: ImageVector? = null
