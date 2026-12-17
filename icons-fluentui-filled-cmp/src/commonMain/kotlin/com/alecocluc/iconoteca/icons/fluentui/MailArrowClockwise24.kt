package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowClockwise24: ImageVector
    get() {
        if (_MailArrowClockwise24 != null) {
            return _MailArrowClockwise24!!
        }
        _MailArrowClockwise24 = ImageVector.Builder(
            name = "MailArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.63f)
                arcTo(6f, 6f, 0f, true, false, 24f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.69f, -3.51f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(0.01f)
                horizontalLineTo(19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(0.75f)
                close()
                moveToRelative(-12f, 5.5f)
                curveToRelative(0f, 2.07f, 0.9f, 3.93f, 2.32f, 5.21f)
                lineToRelative(-1.32f, 0.7f)
                lineToRelative(-9.98f, -5.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                horizontalLineToRelative(6.12f)
                curveToRelative(-0.24f, 0.7f, -0.37f, 1.46f, -0.37f, 2.25f)
                close()
                moveToRelative(11f, 10.5f)
                verticalLineTo(12f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -7.3f, 0.43f)
                lineToRelative(-2.35f, 1.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                close()
            }
        }.build()
        return _MailArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise24: ImageVector? = null
