package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Avianex: ImageVector
    get() {
        if (_Avianex != null) {
            return _Avianex!!
        }
        _Avianex = ImageVector.Builder(
            name = "Avianex",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453.2f, 32f)
                lineToRelative(-312f, 0f)
                curveTo(102.3f, 32f, 65f, 63.2f, 57.9f, 101.7f)
                lineTo(1.3f, 410.3f)
                curveTo(-5.8f, 448.8f, 20f, 480f, 59f, 480f)
                lineToRelative(312f, 0f)
                curveToRelative(38.9f, 0f, 76.2f, -31.2f, 83.3f, -69.7f)
                lineTo(511f, 101.8f)
                curveTo(518f, 63.2f, 492.2f, 32f, 453.2f, 32f)
                close()
                moveTo(395f, 379.3f)
                lineToRelative(-32f, 13.5f)
                lineToRelative(-115.4f, -110f)
                curveToRelative(-14.7f, 10f, -29.2f, 19.5f, -41.7f, 27.1f)
                lineToRelative(22.1f, 64.2f)
                lineToRelative(-17.9f, 12.7f)
                lineToRelative(-40.6f, -61f)
                lineToRelative(-52.4f, -48.1f)
                lineToRelative(15.7f, -15.4f)
                lineToRelative(58f, 31.1f)
                curveToRelative(9.3f, -10.5f, 20.8f, -22.6f, 32.8f, -34.9f)
                lineToRelative(-20.5f, -29.6f)
                lineToRelative(-68.8f, -99.8f)
                lineToRelative(18.8f, -28.9f)
                lineToRelative(8.9f, -4.8f)
                lineToRelative(103.1f, 112.4f)
                lineToRelative(4.9f, 4.5f)
                curveToRelative(19.4f, -18.8f, 33.8f, -32.4f, 33.8f, -32.4f)
                curveToRelative(7.7f, -6.5f, 21.5f, -2.9f, 30.7f, 7.9f)
                curveToRelative(9f, 10.5f, 10.6f, 24.7f, 2.7f, 31.3f)
                curveToRelative(-1.8f, 1.3f, -15.5f, 11.4f, -35.3f, 25.6f)
                lineToRelative(4.5f, 7.3f)
                lineToRelative(94.9f, 119.4f)
                lineToRelative(-6.3f, 7.9f)
                close()
            }
        }.build()
        return _Avianex!!
    }

@Suppress("ObjectPropertyName")
private var _Avianex: ImageVector? = null
