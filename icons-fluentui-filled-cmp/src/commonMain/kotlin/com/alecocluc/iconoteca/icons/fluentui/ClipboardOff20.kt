package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardOff20: ImageVector
    get() {
        if (_ClipboardOff20 != null) {
            return _ClipboardOff20!!
        }
        _ClipboardOff20 = ImageVector.Builder(
            name = "ClipboardOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.16f, -1.16f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 18f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineTo(4.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(11.5f, 2f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9.38f)
                lineTo(5.16f, 3.04f)
                curveTo(5.26f, 3f, 5.38f, 3f, 5.5f, 3f)
                horizontalLineToRelative(1.58f)
                curveToRelative(0.21f, -0.58f, 0.77f, -1f, 1.42f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ClipboardOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardOff20: ImageVector? = null
