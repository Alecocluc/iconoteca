package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Eraser: ImageVector
    get() {
        if (_Eraser != null) {
            return _Eraser!!
        }
        _Eraser = ImageVector.Builder(
            name = "Eraser",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.5f, 416f)
                lineToRelative(123f, 0f)
                lineToRelative(65.3f, -65.3f)
                lineToRelative(-173.5f, -173.5f)
                lineToRelative(-126.7f, 126.7f)
                lineToRelative(112f, 112f)
                close()
                moveTo(224f, 480f)
                lineToRelative(-45.5f, 0f)
                curveToRelative(-17f, 0f, -33.3f, -6.7f, -45.3f, -18.7f)
                lineTo(17f, 345f)
                curveTo(6.1f, 334.1f, 0f, 319.4f, 0f, 304f)
                reflectiveCurveToRelative(6.1f, -30.1f, 17f, -41f)
                lineTo(263f, 17f)
                curveTo(273.9f, 6.1f, 288.6f, 0f, 304f, 0f)
                reflectiveCurveToRelative(30.1f, 6.1f, 41f, 17f)
                lineTo(527f, 199f)
                curveToRelative(10.9f, 10.9f, 17f, 25.6f, 17f, 41f)
                reflectiveCurveToRelative(-6.1f, 30.1f, -17f, 41f)
                lineToRelative(-135f, 135f)
                lineToRelative(120f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-288f, 0f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
