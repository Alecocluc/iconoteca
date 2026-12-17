package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDown16: ImageVector
    get() {
        if (_CaretDown16 != null) {
            return _CaretDown16!!
        }
        _CaretDown16 = ImageVector.Builder(
            name = "CaretDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.96f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.82f, 1.57f)
                lineToRelative(2.63f, 3.79f)
                curveToRelative(0.6f, 0.85f, 1.86f, 0.85f, 2.46f, 0f)
                lineToRelative(2.63f, -3.79f)
                arcTo(1f, 1f, 0f, false, false, 11.04f, 5f)
                horizontalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretDown16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown16: ImageVector? = null
