package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailReadMultiple32: ImageVector
    get() {
        if (_MailReadMultiple32 != null) {
            return _MailReadMultiple32!!
        }
        _MailReadMultiple32 = ImageVector.Builder(
            name = "MailReadMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 4.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0f)
                lineToRelative(9.11f, 5.17f)
                curveToRelative(0.41f, 0.24f, 0.73f, 0.59f, 0.92f, 1f)
                lineToRelative(-10.03f, 5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineToRelative(-10.03f, -5.8f)
                curveToRelative(0.2f, -0.41f, 0.51f, -0.76f, 0.92f, -1f)
                lineToRelative(9.11f, -5.17f)
                close()
                moveTo(4f, 11.27f)
                lineToRelative(9.75f, 5.63f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, 0f)
                lineTo(25f, 11.27f)
                verticalLineToRelative(8.23f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-14f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-8.23f)
                close()
                moveTo(15.24f, 3.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.48f, 0f)
                lineTo(4.64f, 8.37f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 11.2f)
                verticalLineToRelative(8.3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 24f)
                horizontalLineToRelative(14f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8.3f)
                curveToRelative(0f, -1.17f, -0.63f, -2.25f, -1.64f, -2.83f)
                lineTo(15.24f, 3.2f)
                close()
                moveTo(7.67f, 26f)
                curveToRelative(0.77f, 0.63f, 1.76f, 1f, 2.83f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-6.15f)
                curveToRelative(0f, -0.9f, -0.37f, -1.74f, -1f, -2.34f)
                verticalLineToRelative(8.49f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5.5f, 5.5f)
                horizontalLineTo(7.67f)
                close()
            }
        }.build()
        return _MailReadMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple32: ImageVector? = null
