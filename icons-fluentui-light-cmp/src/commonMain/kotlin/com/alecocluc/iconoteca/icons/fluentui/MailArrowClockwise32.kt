package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.MailArrowClockwise32: ImageVector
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
                moveTo(30f, 22.5f)
                verticalLineToRelative(-6.8f)
                curveToRelative(-0.31f, 0.29f, -0.65f, 0.55f, -1f, 0.78f)
                verticalLineToRelative(6.02f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 22.5f)
                verticalLineTo(11.35f)
                lineToRelative(12.76f, 7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineToRelative(3.11f, -1.73f)
                curveToRelative(-0.32f, -0.2f, -0.62f, -0.4f, -0.91f, -0.64f)
                lineTo(16f, 17.43f)
                lineTo(3f, 10.2f)
                verticalLineTo(9.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(9.01f)
                curveToRelative(0.12f, -0.34f, 0.27f, -0.68f, 0.43f, -1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _MailArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise32: ImageVector? = null
