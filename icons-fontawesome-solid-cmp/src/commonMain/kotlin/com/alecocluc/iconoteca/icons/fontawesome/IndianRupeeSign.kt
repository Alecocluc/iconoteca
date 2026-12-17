package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.IndianRupeeSign: ImageVector
    get() {
        if (_IndianRupeeSign != null) {
            return _IndianRupeeSign!!
        }
        _IndianRupeeSign = ImageVector.Builder(
            name = "IndianRupeeSign",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(264f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-76.7f, 0f)
                curveToRelative(17.7f, 19.8f, 30.1f, 44.6f, 34.7f, 72f)
                lineToRelative(42f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-42f, 0f)
                curveToRelative(-10.4f, 62.2f, -60.8f, 110.9f, -123.8f, 118.9f)
                lineTo(274.6f, 422f)
                curveToRelative(14.4f, 10.3f, 17.7f, 30.3f, 7.4f, 44.6f)
                reflectiveCurveToRelative(-30.3f, 17.7f, -44.6f, 7.4f)
                lineTo(13.4f, 314f)
                curveTo(2.1f, 306f, -2.7f, 291.5f, 1.5f, 278.2f)
                reflectiveCurveTo(18.1f, 256f, 32f, 256f)
                lineToRelative(80f, 0f)
                curveToRelative(35.8f, 0f, 66.1f, -23.5f, 76.3f, -56f)
                lineTo(24f, 200f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(164.3f, 0f)
                curveToRelative(-10.2f, -32.5f, -40.5f, -56f, -76.3f, -56f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                close()
            }
        }.build()
        return _IndianRupeeSign!!
    }

@Suppress("ObjectPropertyName")
private var _IndianRupeeSign: ImageVector? = null
