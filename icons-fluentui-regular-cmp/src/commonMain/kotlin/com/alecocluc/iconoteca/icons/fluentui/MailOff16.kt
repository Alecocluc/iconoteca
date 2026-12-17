package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOff16: ImageVector
    get() {
        if (_MailOff16 != null) {
            return _MailOff16!!
        }
        _MailOff16 = ImageVector.Builder(
            name = "MailOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.27f, 12.98f)
                lineToRelative(1.88f, 1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.59f, 1.6f)
                arcTo(2f, 2f, 0f, false, false, 2f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.1f, 0f, 0.18f, 0f, 0.27f, -0.02f)
                close()
                moveTo(11.3f, 12f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(0.32f, -0.17f)
                lineTo(11.29f, 12f)
                close()
                moveTo(7.4f, 8.11f)
                lineTo(3f, 5.74f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, -0.84f)
                lineTo(7.4f, 8.11f)
                close()
                moveTo(13f, 5.74f)
                lineToRelative(-3.34f, 1.8f)
                lineToRelative(0.74f, 0.74f)
                lineToRelative(2.6f, -1.4f)
                verticalLineToRelative(4f)
                lineToRelative(0.86f, 0.86f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.74f)
                close()
            }
        }.build()
        return _MailOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff16: ImageVector? = null
