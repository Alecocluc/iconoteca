package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown28: ImageVector
    get() {
        if (_ArrowDown28 != null) {
            return _ArrowDown28!!
        }
        _ArrowDown28 = ImageVector.Builder(
            name = "ArrowDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.71f, 15.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(15f, 21.67f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(17.67f)
                lineTo(5.71f, 14.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(8.82f, 8.93f)
                curveToRelative(0.5f, 0.5f, 1.3f, 0.5f, 1.78f, 0f)
                lineToRelative(8.82f, -8.93f)
                close()
            }
        }.build()
        return _ArrowDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown28: ImageVector? = null
