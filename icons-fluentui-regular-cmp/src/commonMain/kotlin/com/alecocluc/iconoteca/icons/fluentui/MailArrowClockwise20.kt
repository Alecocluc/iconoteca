package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowClockwise20: ImageVector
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
                moveToRelative(-1f, 9.4f)
                verticalLineToRelative(4.1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7.96f)
                lineToRelative(6.75f, 3.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineToRelative(2.23f, -1.31f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -1.04f, -0.55f)
                lineToRelative(-1.44f, 0.85f)
                lineTo(3f, 6.8f)
                verticalLineToRelative(-0.3f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineToRelative(4.52f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.74f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.48f, -1f, 0.66f)
                close()
            }
        }.build()
        return _MailArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowClockwise20: ImageVector? = null
