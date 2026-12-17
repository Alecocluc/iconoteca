package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailAlert32: ImageVector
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
                moveTo(24.5f, 1.5f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(2.66f)
                lineToRelative(-2.3f, 2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, 1.24f)
                horizontalLineToRelative(13.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, -1.25f)
                lineToRelative(-2.3f, -2.6f)
                verticalLineTo(6.5f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.24f, -2f)
                horizontalLineToRelative(4.49f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.25f, 2f)
                close()
                moveTo(6.5f, 5f)
                horizontalLineToRelative(11.67f)
                curveToRelative(-0.07f, 0.32f, -0.13f, 0.66f, -0.15f, 1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 9.5f)
                verticalLineToRelative(0.7f)
                lineToRelative(13f, 7.23f)
                lineToRelative(4.77f, -2.65f)
                curveToRelative(0.04f, 0.35f, 0.14f, 0.68f, 0.27f, 1f)
                lineToRelative(-4.8f, 2.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(3f, 11.35f)
                verticalLineTo(22.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailAlert32!!
    }

@Suppress("ObjectPropertyName")
private var _MailAlert32: ImageVector? = null
