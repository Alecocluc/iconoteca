package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDown20: ImageVector
    get() {
        if (_CaretDown20 != null) {
            return _CaretDown20!!
        }
        _CaretDown20 = ImageVector.Builder(
            name = "CaretDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.78f, 1.63f)
                lineToRelative(3.81f, 4.72f)
                curveToRelative(0.6f, 0.74f, 1.74f, 0.74f, 2.34f, 0f)
                lineToRelative(3.81f, -4.72f)
                arcTo(1f, 1f, 0f, false, false, 14.2f, 7f)
                horizontalLineTo(5.8f)
                close()
            }
        }.build()
        return _CaretDown20!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown20: ImageVector? = null
