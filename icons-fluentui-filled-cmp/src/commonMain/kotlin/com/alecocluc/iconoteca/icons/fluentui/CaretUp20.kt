package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretUp20: ImageVector
    get() {
        if (_CaretUp20 != null) {
            return _CaretUp20!!
        }
        _CaretUp20 = ImageVector.Builder(
            name = "CaretUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 13.9f)
                arcToRelative(1f, 1f, 0f, false, true, -0.78f, -1.62f)
                lineToRelative(3.81f, -4.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.34f, 0f)
                lineToRelative(3.81f, 4.72f)
                arcToRelative(1f, 1f, 0f, false, true, -0.78f, 1.63f)
                horizontalLineTo(5.8f)
                close()
            }
        }.build()
        return _CaretUp20!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp20: ImageVector? = null
