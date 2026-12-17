package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.BellSlash: ImageVector
    get() {
        if (_BellSlash != null) {
            return _BellSlash!!
        }
        _BellSlash = ImageVector.Builder(
            name = "BellSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-87.8f, -87.8f)
                curveToRelative(17.5f, -3.3f, 30.8f, -18.7f, 30.8f, -37.1f)
                curveToRelative(0f, -6.7f, -1.8f, -13.3f, -5.1f, -19f)
                lineTo(485f, 321.7f)
                curveToRelative(-19f, -32.6f, -29f, -69.6f, -29f, -107.3f)
                lineToRelative(0f, -14.5f)
                curveToRelative(0f, -84.6f, -62.6f, -154.7f, -144f, -166.3f)
                lineToRelative(0f, -9.7f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 9.7f)
                curveToRelative(-42.2f, 6f, -79.4f, 27.8f, -105.4f, 59.1f)
                lineTo(41f, -24.9f)
                close()
                moveTo(192.8f, 126.9f)
                curveTo(214.7f, 98.4f, 249.2f, 80f, 288f, 80f)
                curveTo(354.3f, 80f, 408f, 133.7f, 408f, 200f)
                lineToRelative(0f, 14.5f)
                curveToRelative(0f, 46.2f, 12.3f, 91.5f, 35.5f, 131.4f)
                lineToRelative(12.9f, 22.1f)
                lineToRelative(-22.6f, 0f)
                lineToRelative(-241.1f, -241.1f)
                close()
                moveTo(132.5f, 345.9f)
                curveToRelative(19.5f, -33.4f, 31.3f, -70.7f, 34.6f, -109f)
                lineToRelative(-46.7f, -46.7f)
                curveToRelative(-0.2f, 3.3f, -0.3f, 6.6f, -0.3f, 9.9f)
                lineToRelative(0f, 14.5f)
                curveToRelative(0f, 37.7f, -10f, 74.7f, -29f, 107.3f)
                lineTo(69.1f, 359.2f)
                curveToRelative(-3.4f, 5.8f, -5.1f, 12.3f, -5.1f, 19f)
                curveToRelative(0f, 20.9f, 16.9f, 37.8f, 37.8f, 37.8f)
                lineToRelative(244.4f, 0f)
                lineToRelative(-48f, -48f)
                lineToRelative(-178.6f, 0f)
                lineToRelative(12.9f, -22.1f)
                close()
                moveTo(220.1f, 464f)
                curveToRelative(9.9f, 28f, 36.6f, 48f, 67.9f, 48f)
                reflectiveCurveToRelative(58f, -20f, 67.9f, -48f)
                lineToRelative(-135.8f, 0f)
                close()
            }
        }.build()
        return _BellSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSlash: ImageVector? = null
