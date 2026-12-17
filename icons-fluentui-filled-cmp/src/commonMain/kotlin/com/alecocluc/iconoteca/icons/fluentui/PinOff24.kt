package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PinOff24: ImageVector
    get() {
        if (_PinOff24 != null) {
            return _PinOff24!!
        }
        _PinOff24 = ImageVector.Builder(
            name = "PinOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(5.9f, 5.9f)
                lineToRelative(-3.3f, 1.15f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.49f, 2.07f)
                lineToRelative(3.1f, 3.1f)
                lineTo(3f, 19.94f)
                verticalLineTo(21f)
                horizontalLineToRelative(1.06f)
                lineToRelative(4.44f, -4.44f)
                lineToRelative(3.1f, 3.1f)
                curveToRelative(0.66f, 0.66f, 1.77f, 0.4f, 2.07f, -0.47f)
                lineToRelative(1.14f, -3.31f)
                lineToRelative(5.91f, 5.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(17.07f, 9.94f)
                lineToRelative(-3.34f, 1.67f)
                lineTo(10.17f, 7f)
                lineToRelative(1.67f, -3.34f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 4.4f, -0.72f)
                lineToRelative(4.83f, 4.83f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.72f, 4.4f)
                close()
            }
        }.build()
        return _PinOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff24: ImageVector? = null
