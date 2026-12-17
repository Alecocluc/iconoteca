package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HexagonNodes: ImageVector
    get() {
        if (_HexagonNodes != null) {
            return _HexagonNodes!!
        }
        _HexagonNodes = ImageVector.Builder(
            name = "HexagonNodes",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 106.6f)
                curveToRelative(18.9f, -9f, 32f, -28.3f, 32f, -50.6f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                reflectiveCurveToRelative(-56f, 25.1f, -56f, 56f)
                curveToRelative(0f, 22.3f, 13.1f, 41.6f, 32f, 50.6f)
                lineToRelative(0f, 98.8f)
                curveToRelative(-2.8f, 1.3f, -5.5f, 2.9f, -8f, 4.7f)
                lineToRelative(-80.1f, -45.8f)
                curveToRelative(1.6f, -20.8f, -8.6f, -41.6f, -27.9f, -52.8f)
                curveTo(57.2f, 96f, 23f, 105.2f, 7.5f, 132f)
                reflectiveCurveTo(1.2f, 193f, 28f, 208.5f)
                curveToRelative(1.3f, 0.8f, 2.6f, 1.5f, 4f, 2.1f)
                lineToRelative(0f, 90.8f)
                curveToRelative(-1.3f, 0.6f, -2.7f, 1.3f, -4f, 2.1f)
                curveTo(1.2f, 319f, -8f, 353.2f, 7.5f, 380f)
                reflectiveCurveTo(57.2f, 416f, 84f, 400.5f)
                curveToRelative(19.3f, -11.1f, 29.4f, -32f, 27.8f, -52.8f)
                lineToRelative(50.5f, -28.9f)
                curveToRelative(-11.5f, -11.2f, -19.9f, -25.6f, -23.8f, -41.7f)
                lineTo(88f, 306.1f)
                curveToRelative(-2.6f, -1.8f, -5.2f, -3.3f, -8f, -4.7f)
                lineToRelative(0f, -90.8f)
                curveToRelative(2.8f, -1.3f, 5.5f, -2.9f, 8f, -4.7f)
                lineToRelative(80.1f, 45.8f)
                curveToRelative(-0.1f, 1.4f, -0.2f, 2.8f, -0.2f, 4.3f)
                curveToRelative(0f, 22.3f, 13.1f, 41.6f, 32f, 50.6f)
                lineToRelative(0f, 98.8f)
                curveToRelative(-18.9f, 9f, -32f, 28.3f, -32f, 50.6f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                reflectiveCurveToRelative(56f, -25.1f, 56f, -56f)
                curveToRelative(0f, -22.3f, -13.1f, -41.6f, -32f, -50.6f)
                lineToRelative(0f, -98.8f)
                curveToRelative(2.8f, -1.3f, 5.5f, -2.9f, 8f, -4.7f)
                lineToRelative(80.1f, 45.8f)
                curveToRelative(-1.6f, 20.8f, 8.6f, 41.6f, 27.8f, 52.8f)
                curveToRelative(26.8f, 15.5f, 61f, 6.3f, 76.5f, -20.5f)
                reflectiveCurveToRelative(6.3f, -61f, -20.5f, -76.5f)
                curveToRelative(-1.3f, -0.8f, -2.7f, -1.5f, -4f, -2.1f)
                lineToRelative(0f, -90.8f)
                curveToRelative(1.4f, -0.6f, 2.7f, -1.3f, 4f, -2.1f)
                curveToRelative(26.8f, -15.5f, 36f, -49.7f, 20.5f, -76.5f)
                reflectiveCurveTo(390.8f, 96f, 364f, 111.5f)
                curveToRelative(-19.3f, 11.1f, -29.4f, 32f, -27.8f, 52.8f)
                lineToRelative(-50.6f, 28.9f)
                curveToRelative(11.5f, 11.2f, 19.9f, 25.6f, 23.8f, 41.7f)
                lineTo(360f, 205.9f)
                curveToRelative(2.6f, 1.8f, 5.2f, 3.3f, 8f, 4.7f)
                lineToRelative(0f, 90.8f)
                curveToRelative(-2.8f, 1.3f, -5.5f, 2.9f, -8f, 4.6f)
                lineToRelative(-80.1f, -45.8f)
                curveToRelative(0.1f, -1.4f, 0.2f, -2.8f, 0.2f, -4.3f)
                curveToRelative(0f, -22.3f, -13.1f, -41.6f, -32f, -50.6f)
                lineToRelative(0f, -98.8f)
                close()
            }
        }.build()
        return _HexagonNodes!!
    }

@Suppress("ObjectPropertyName")
private var _HexagonNodes: ImageVector? = null
