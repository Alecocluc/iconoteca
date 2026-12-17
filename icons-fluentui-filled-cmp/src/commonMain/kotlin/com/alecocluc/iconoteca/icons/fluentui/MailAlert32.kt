package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAlert32: ImageVector
    get() {
        if (_MailAlert32 != null) {
            return _MailAlert32!!
        }
        _MailAlert32 = ImageVector.Builder(
            name = "MailAlert32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.73f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, 9.77f, 1.5f)
                verticalLineToRelative(2.66f)
                lineToRelative(2.3f, 2.6f)
                curveToRelative(0.43f, 0.46f, 0.11f, 1.2f, -0.5f, 1.24f)
                horizontalLineTo(17.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.5f, -1.25f)
                lineToRelative(2.3f, -2.6f)
                verticalLineTo(6.5f)
                arcToRelative(5f, 5f, 0f, false, true, 0.23f, -1.5f)
                close()
                moveToRelative(4.77f, 11.5f)
                arcToRelative(2.3f, 2.3f, 0f, false, true, -1.86f, -0.94f)
                curveToRelative(-0.22f, -0.3f, -0.36f, -0.67f, -0.38f, -1.06f)
                horizontalLineToRelative(4.48f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.24f, 2f)
                close()
                moveTo(18f, 6.5f)
                curveToRelative(0f, -0.52f, 0.06f, -1.02f, 0.17f, -1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.3f)
                lineToRelative(1.48f, 0.82f)
                lineTo(16f, 16.86f)
                lineToRelative(4.4f, -2.36f)
                horizontalLineToRelative(-2.8f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.53f, -3.74f)
                lineTo(18f, 8.59f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(12f, 16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(0.1f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -6.93f, 1.67f)
                lineToRelative(-4.85f, 2.61f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-13.02f, -7f)
                lineToRelative(-0.51f, -0.3f)
                verticalLineTo(22.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _MailAlert32!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert32: ImageVector? = null
