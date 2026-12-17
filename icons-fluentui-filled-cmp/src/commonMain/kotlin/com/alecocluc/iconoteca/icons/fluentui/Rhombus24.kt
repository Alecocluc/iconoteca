package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rhombus24: ImageVector
    get() {
        if (_Rhombus24 != null) {
            return _Rhombus24!!
        }
        _Rhombus24 = ImageVector.Builder(
            name = "Rhombus24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 5.4f)
                arcTo(2.25f, 2.25f, 0f, false, true, 7.9f, 4f)
                horizontalLineToRelative(12.85f)
                curveToRelative(1.6f, 0f, 2.69f, 1.61f, 2.09f, 3.1f)
                lineTo(18.2f, 18.6f)
                arcTo(2.25f, 2.25f, 0f, false, true, 16.1f, 20f)
                horizontalLineTo(3.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.08f, -3.1f)
                lineTo(5.8f, 5.4f)
                close()
            }
        }.build()
        return _Rhombus24!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus24: ImageVector? = null
