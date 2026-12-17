package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailList32: ImageVector
    get() {
        if (_MailList32 != null) {
            return _MailList32!!
        }
        _MailList32 = ImageVector.Builder(
            name = "MailList32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(-1f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(6.5f, 5f)
                horizontalLineToRelative(9f)
                curveToRelative(-0.34f, 0.26f, -0.62f, 0.6f, -0.8f, 1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 9.5f)
                verticalLineToRelative(0.7f)
                lineToRelative(13f, 7.23f)
                lineToRelative(7.07f, -3.93f)
                horizontalLineToRelative(2.06f)
                lineToRelative(-8.89f, 4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(3f, 11.35f)
                verticalLineTo(22.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailList32!!
    }

@Suppress("ObjectPropertyName")
private var _MailList32: ImageVector? = null
