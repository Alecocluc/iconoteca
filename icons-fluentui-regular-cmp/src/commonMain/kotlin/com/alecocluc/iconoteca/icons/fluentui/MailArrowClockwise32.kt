package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowClockwise32: ImageVector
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
                moveToRelative(-24f, 3f)
                horizontalLineToRelative(9.44f)
                curveToRelative(-0.32f, 0.63f, -0.56f, 1.3f, -0.72f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                lineToRelative(2.06f, -1.1f)
                curveToRelative(0.56f, 0.5f, 1.19f, 0.92f, 1.86f, 1.26f)
                lineToRelative(-3.45f, 1.86f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(4f, 12.68f)
                verticalLineToRelative(9.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5.44f)
                curveToRelative(0.73f, -0.36f, 1.4f, -0.81f, 2f, -1.35f)
                verticalLineToRelative(6.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise32: ImageVector? = null
