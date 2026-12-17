package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowClockwise20: ImageVector
    get() {
        if (_MailArrowClockwise20 != null) {
            return _MailArrowClockwise20!!
        }
        _MailArrowClockwise20 = ImageVector.Builder(
            name = "MailArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.76f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2f, 3.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.7f, -3f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 18f, 3f)
                verticalLineTo(1f)
                close()
                moveTo(9f, 5.5f)
                curveToRelative(0f, 1.9f, 0.97f, 3.59f, 2.44f, 4.57f)
                lineToRelative(-1.44f, 0.85f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(4.7f)
                curveToRelative(-0.13f, 0.48f, -0.2f, 0.98f, -0.2f, 1.5f)
                close()
                moveToRelative(9f, 9f)
                verticalLineTo(9.74f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -5.52f, 0.88f)
                lineToRelative(-2.23f, 1.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(2f, 7.37f)
                verticalLineToRelative(7.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
        }.build()
        return _MailArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise20: ImageVector? = null
