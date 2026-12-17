package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowClockwise16: ImageVector
    get() {
        if (_MailArrowClockwise16 != null) {
            return _MailArrowClockwise16!!
        }
        _MailArrowClockwise16 = ImageVector.Builder(
            name = "MailArrowClockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.76f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2f, 3.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.7f, -3f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14f, 3f)
                verticalLineTo(1f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(2.02f)
                lineTo(5f, 5.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.54f, 4.64f)
                lineToRelative(-0.54f, 0.3f)
                lineTo(1f, 7.2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(4.24f, 6.44f)
                lineToRelative(1.4f, -0.76f)
                arcTo(5.5f, 5.5f, 0f, false, false, 13f, 10.4f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.34f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
        }.build()
        return _MailArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise16: ImageVector? = null
