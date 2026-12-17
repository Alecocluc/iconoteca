package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PanToolAlt: ImageVector
    get() {
        if (_PanToolAlt != null) {
            return _PanToolAlt!!
        }
        _PanToolAlt = ImageVector.Builder(
            name = "PanToolAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.98f, 14.82f)
                lineToRelative(-0.63f, 4.46f)
                curveToRelative(-0.14f, 0.99f, -0.99f, 1.72f, -1.98f, 1.72f)
                horizontalLineToRelative(-6.16f)
                curveToRelative(-0.53f, 0f, -1.29f, -0.21f, -1.66f, -0.59f)
                lineTo(5f, 15.62f)
                lineToRelative(0.83f, -0.84f)
                curveToRelative(0.24f, -0.24f, 0.58f, -0.35f, 0.92f, -0.28f)
                lineToRelative(3.25f, 0.74f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.91f)
                curveToRelative(0.31f, 0f, 0.62f, 0.07f, 0.89f, 0.21f)
                lineToRelative(4.09f, 2.04f)
                curveToRelative(0.77f, 0.39f, 1.21f, 1.22f, 1.09f, 2.07f)
                close()
            }
        }.build()
        return _PanToolAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PanToolAlt: ImageVector? = null
