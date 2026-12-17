package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardOff16: ImageVector
    get() {
        if (_ClipboardOff16 != null) {
            return _ClipboardOff16!!
        }
        _ClipboardOff16 = ImageVector.Builder(
            name = "ClipboardOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.16f, -1.16f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11.5f, 15f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(3.7f)
                lineTo(1.15f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(9.5f, 1f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7.38f)
                lineTo(4.16f, 2.04f)
                curveTo(4.26f, 2f, 4.38f, 2f, 4.5f, 2f)
                horizontalLineToRelative(0.58f)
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
        return _ClipboardOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardOff16: ImageVector? = null
