package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hexagon12: ImageVector
    get() {
        if (_Hexagon12 != null) {
            return _Hexagon12!!
        }
        _Hexagon12 = ImageVector.Builder(
            name = "Hexagon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.41f, 2f)
                curveToRelative(-0.44f, 0f, -0.85f, 0.24f, -1.08f, 0.63f)
                lineTo(1.75f, 5.38f)
                curveToRelative(-0.23f, 0.38f, -0.23f, 0.86f, 0f, 1.24f)
                lineToRelative(1.58f, 2.75f)
                curveToRelative(0.23f, 0.4f, 0.64f, 0.63f, 1.08f, 0.63f)
                horizontalLineToRelative(3.17f)
                curveToRelative(0.45f, 0f, 0.86f, -0.24f, 1.09f, -0.63f)
                lineToRelative(1.58f, -2.75f)
                curveToRelative(0.23f, -0.38f, 0.23f, -0.86f, 0f, -1.24f)
                lineTo(8.67f, 2.63f)
                arcTo(1.25f, 1.25f, 0f, false, false, 7.58f, 2f)
                horizontalLineTo(4.41f)
                close()
            }
        }.build()
        return _Hexagon12!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon12: ImageVector? = null
