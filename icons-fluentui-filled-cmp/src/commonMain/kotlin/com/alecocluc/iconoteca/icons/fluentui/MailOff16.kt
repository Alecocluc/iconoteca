package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOff16: ImageVector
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
                verticalLineToRelative(0.2f)
                lineToRelative(5.4f, 2.91f)
                lineToRelative(1.16f, 1.16f)
                lineToRelative(-0.32f, 0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(2f, 6.34f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(0.1f, 0f, 0.18f, 0f, 0.27f, -0.02f)
                close()
                moveToRelative(-1.87f, -4.7f)
                lineToRelative(3.46f, 3.46f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                verticalLineTo(6.34f)
                lineToRelative(-3.6f, 1.94f)
                close()
                moveTo(5.12f, 3f)
                lineToRelative(4.54f, 4.54f)
                lineTo(14f, 5.2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                close()
            }
        }.build()
        return _MailOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff16: ImageVector? = null
