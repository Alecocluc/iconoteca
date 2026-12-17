package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HatCowboy: ImageVector
    get() {
        if (_HatCowboy != null) {
            return _HatCowboy!!
        }
        _HatCowboy = ImageVector.Builder(
            name = "HatCowboy",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182.2f, 76.1f)
                lineTo(130.8f, 307.5f)
                curveTo(145.5f, 324.9f, 167.4f, 336f, 192f, 336f)
                lineToRelative(256f, 0f)
                curveToRelative(24.6f, 0f, 46.5f, -11.1f, 61.2f, -28.5f)
                lineTo(457.8f, 76.1f)
                curveToRelative(-5.7f, -25.8f, -28.6f, -44.1f, -55f, -44.1f)
                curveToRelative(-12.2f, 0f, -24.1f, 4f, -33.8f, 11.3f)
                lineToRelative(-4.7f, 3.5f)
                curveToRelative(-26.3f, 19.7f, -62.4f, 19.7f, -88.6f, 0f)
                lineTo(271f, 43.3f)
                curveToRelative(-9.8f, -7.3f, -21.6f, -11.3f, -33.8f, -11.3f)
                curveToRelative(-26.4f, 0f, -49.3f, 18.3f, -55f, 44.1f)
                close()
                moveTo(64f, 256f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 238.3f, 0f, 256f)
                curveTo(0f, 362f, 86f, 448f, 192f, 448f)
                lineToRelative(256f, 0f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineToRelative(-256f, 0f)
                curveToRelative(-70.7f, 0f, -128f, -57.3f, -128f, -128f)
                close()
            }
        }.build()
        return _HatCowboy!!
    }

@Suppress("ObjectPropertyName")
private var _HatCowboy: ImageVector? = null
