package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailList32: ImageVector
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
                moveToRelative(2.51f, 11.87f)
                lineToRelative(13.02f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineToRelative(10f, -5.38f)
                horizontalLineTo(30f)
                verticalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineTo(11.59f)
                lineToRelative(0.51f, 0.28f)
                close()
                moveToRelative(13f, -6.87f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 13.5f)
                horizontalLineToRelative(5.25f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(9f)
                close()
                moveTo(30f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _MailList32!!
    }

@Suppress("ObjectPropertyName")
private var _MailList32: ImageVector? = null
