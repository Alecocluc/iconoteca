package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowClockwise32: ImageVector
    get() {
        if (_MailArrowClockwise32 != null) {
            return _MailArrowClockwise32!!
        }
        _MailArrowClockwise32 = ImageVector.Builder(
            name = "MailArrowClockwise32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.5f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 3f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -2.34f, -4.5f)
                horizontalLineTo(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(2f)
                close()
                moveTo(15f, 9f)
                curveToRelative(0f, 2.7f, 1.18f, 5.1f, 3.06f, 6.76f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(9.44f)
                arcTo(8.96f, 8.96f, 0f, false, false, 15f, 9f)
                close()
                moveToRelative(1.47f, 9.88f)
                lineToRelative(3.45f, -1.86f)
                arcTo(8.96f, 8.96f, 0f, false, false, 30f, 15.71f)
                verticalLineToRelative(6.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineTo(11.59f)
                lineToRelative(0.51f, 0.28f)
                lineToRelative(13.02f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                close()
            }
        }.build()
        return _MailArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise32: ImageVector? = null
