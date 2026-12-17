package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDown24: ImageVector
    get() {
        if (_CaretDown24 != null) {
            return _CaretDown24!!
        }
        _CaretDown24 = ImageVector.Builder(
            name = "CaretDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.1f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.94f, 2.07f)
                lineToRelative(5.52f, 6.31f)
                curveToRelative(0.7f, 0.8f, 1.94f, 0.8f, 2.64f, 0f)
                lineToRelative(5.52f, -6.3f)
                curveToRelative(0.7f, -0.82f, 0.13f, -2.08f, -0.94f, -2.08f)
                horizontalLineTo(6.1f)
                close()
            }
        }.build()
        return _CaretDown24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown24: ImageVector? = null
