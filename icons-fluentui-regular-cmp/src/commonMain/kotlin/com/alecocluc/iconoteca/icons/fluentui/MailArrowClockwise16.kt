package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowClockwise16: ImageVector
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
                moveToRelative(-2f, 9.8f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8.88f)
                lineToRelative(4.76f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(1.4f, -0.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -1.1f, -0.54f)
                lineToRelative(-0.54f, 0.3f)
                lineToRelative(-5f, -2.7f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.6f)
                curveToRelative(-0.32f, 0.16f, -0.65f, 0.3f, -1f, 0.4f)
                close()
            }
        }.build()
        return _MailArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise16: ImageVector? = null
