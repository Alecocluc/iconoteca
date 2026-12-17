package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 144f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                curveToRelative(15.7f, 0f, 30f, 5.6f, 41.2f, 15f)
                curveToRelative(11.2f, -18.6f, 31.6f, -31f, 54.8f, -31f)
                reflectiveCurveToRelative(43.6f, 12.4f, 54.8f, 31f)
                curveToRelative(11.1f, -9.4f, 25.5f, -15f, 41.2f, -15f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                curveToRelative(-14.7f, 0f, -28.3f, -5f, -39.1f, -13.3f)
                lineToRelative(-32f, 48f)
                curveTo(275.3f, 187f, 266f, 192f, 256f, 192f)
                reflectiveCurveToRelative(-19.3f, -5f, -24.9f, -13.3f)
                lineToRelative(-32f, -48f)
                curveTo(188.3f, 139f, 174.7f, 144f, 160f, 144f)
                close()
                moveTo(144f, 352f)
                lineToRelative(48.4f, -24.2f)
                curveToRelative(10.2f, -5.1f, 21.6f, -7.8f, 33f, -7.8f)
                curveToRelative(19.6f, 0f, 38.4f, 7.8f, 52.2f, 21.6f)
                lineToRelative(32.5f, 32.5f)
                curveToRelative(6.3f, 6.3f, 14.9f, 9.9f, 23.8f, 9.9f)
                curveToRelative(11.3f, 0f, 21.8f, -5.6f, 28f, -15f)
                lineToRelative(9.7f, -14.6f)
                lineToRelative(-59f, -66.3f)
                curveToRelative(-9.1f, -10.2f, -22.2f, -16.1f, -35.9f, -16.1f)
                lineToRelative(-41.8f, 0f)
                curveToRelative(-13.7f, 0f, -26.8f, 5.9f, -35.9f, 16.1f)
                lineToRelative(-59.9f, 67.4f)
                lineToRelative(4.7f, -3.5f)
                close()
                moveToRelative(19.4f, -95.8f)
                curveToRelative(18.2f, -20.5f, 44.3f, -32.2f, 71.8f, -32.2f)
                lineToRelative(41.8f, 0f)
                curveToRelative(27.4f, 0f, 53.5f, 11.7f, 71.8f, 32.2f)
                lineToRelative(150.2f, 169f)
                curveToRelative(8.5f, 9.5f, 13.2f, 21.9f, 13.2f, 34.7f)
                curveToRelative(0f, 28.8f, -23.4f, 52.2f, -52.2f, 52.2f)
                lineTo(52.2f, 512f)
                curveTo(23.4f, 512f, 0f, 488.6f, 0f, 459.8f)
                curveTo(0f, 447.1f, 4.7f, 434.7f, 13.2f, 425.2f)
                lineToRelative(150.2f, -169f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
