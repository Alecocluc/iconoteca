package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquareRootVariable: ImageVector
    get() {
        if (_SquareRootVariable != null) {
            return _SquareRootVariable!!
        }
        _SquareRootVariable = ImageVector.Builder(
            name = "SquareRootVariable",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282.6f, 78.1f)
                curveToRelative(8f, -27.3f, 33f, -46.1f, 61.4f, -46.1f)
                lineToRelative(200f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(344f, 96f)
                lineTo(238.7f, 457f)
                curveToRelative(-3.6f, 12.3f, -14.1f, 21.2f, -26.8f, 22.8f)
                reflectiveCurveToRelative(-25.1f, -4.6f, -31.5f, -15.6f)
                lineTo(77.6f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(45.6f, 0f)
                curveToRelative(22.8f, 0f, 43.8f, 12.1f, 55.3f, 31.8f)
                lineToRelative(65.2f, 111.8f)
                lineToRelative(84.4f, -289.5f)
                close()
                moveTo(393.4f, 233.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(41.4f, 41.4f)
                lineToRelative(41.4f, -41.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-41.4f, 41.4f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-41.4f, -41.4f)
                lineToRelative(-41.4f, 41.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(41.4f, -41.4f)
                lineToRelative(-41.4f, -41.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                close()
            }
        }.build()
        return _SquareRootVariable!!
    }

@Suppress("ObjectPropertyName")
private var _SquareRootVariable: ImageVector? = null
