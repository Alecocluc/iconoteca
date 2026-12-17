package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Contao: ImageVector
    get() {
        if (_Contao != null) {
            return _Contao!!
        }
        _Contao = ImageVector.Builder(
            name = "Contao",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(45.4f, 305f)
                curveToRelative(14.4f, 67.1f, 26.4f, 129f, 68.2f, 175f)
                lineTo(34f, 480f)
                curveToRelative(-18.7f, 0f, -34f, -15.2f, -34f, -34f)
                lineTo(0f, 66f)
                curveTo(0f, 47.3f, 15.2f, 32f, 34f, 32f)
                lineToRelative(57.7f, 0f)
                curveToRelative(-13.8f, 12.6f, -26.1f, 27.2f, -36.9f, 43.6f)
                curveToRelative(-45.4f, 70f, -27f, 146.8f, -9.4f, 229.4f)
                close()
                moveTo(478f, 32f)
                lineToRelative(-90.2f, 0f)
                curveToRelative(21.4f, 21.4f, 39.2f, 49.5f, 52.7f, 84.1f)
                lineTo(303.4f, 145.4f)
                curveToRelative(-14.9f, -29f, -37.8f, -53.3f, -82.6f, -43.9f)
                curveToRelative(-24.6f, 5.3f, -41f, 19.3f, -48.3f, 34.6f)
                curveToRelative(-8.8f, 18.7f, -13.2f, 39.8f, 8.2f, 140.3f)
                curveToRelative(21.1f, 100.2f, 33.7f, 117.7f, 49.5f, 131.2f)
                curveToRelative(12.9f, 11.1f, 33.4f, 17f, 58.3f, 11.7f)
                curveToRelative(44.5f, -9.4f, 55.7f, -40.7f, 57.4f, -73.2f)
                lineToRelative(137.4f, -29.6f)
                curveToRelative(3.2f, 71.5f, -18.7f, 125.2f, -57.4f, 163.6f)
                lineToRelative(52.1f, 0f)
                curveToRelative(18.7f, 0f, 34f, -15.2f, 34f, -34f)
                lineTo(512f, 66f)
                curveToRelative(0f, -18.8f, -15.2f, -34f, -34f, -34f)
                close()
            }
        }.build()
        return _Contao!!
    }

@Suppress("ObjectPropertyName")
private var _Contao: ImageVector? = null
