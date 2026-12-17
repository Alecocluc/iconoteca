package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hexagon24: ImageVector
    get() {
        if (_Hexagon24 != null) {
            return _Hexagon24!!
        }
        _Hexagon24 = ImageVector.Builder(
            name = "Hexagon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.1f, 3f)
                curveToRelative(-0.8f, 0f, -1.54f, 0.43f, -1.94f, 1.13f)
                lineToRelative(-3.9f, 6.75f)
                curveToRelative(-0.4f, 0.7f, -0.4f, 1.55f, 0f, 2.24f)
                lineToRelative(3.9f, 6.75f)
                curveToRelative(0.4f, 0.7f, 1.14f, 1.13f, 1.95f, 1.13f)
                horizontalLineToRelative(7.79f)
                curveToRelative(0.8f, 0f, 1.54f, -0.43f, 1.94f, -1.13f)
                lineToRelative(3.9f, -6.75f)
                curveToRelative(0.4f, -0.7f, 0.4f, -1.55f, 0f, -2.24f)
                lineToRelative(-3.9f, -6.75f)
                arcTo(2.25f, 2.25f, 0f, false, false, 15.9f, 3f)
                horizontalLineTo(8.1f)
                close()
            }
        }.build()
        return _Hexagon24!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon24: ImageVector? = null
