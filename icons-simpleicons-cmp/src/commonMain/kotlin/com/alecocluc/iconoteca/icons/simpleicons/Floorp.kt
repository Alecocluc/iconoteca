package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Floorp: ImageVector
    get() {
        if (_Floorp != null) {
            return _Floorp!!
        }
        _Floorp = ImageVector.Builder(
            name = "Floorp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.348f, 1.146f)
                curveToRelative(-1.917f, 0f, -2.807f, 0.326f, -3.84f, 2.116f)
                lineTo(0.717f, 9.852f)
                reflectiveCurveTo(0f, 10.779f, 0f, 11.998f)
                curveToRelative(0f, 1.22f, 0.717f, 2.156f, 0.717f, 2.156f)
                lineToRelative(3.803f, 6.584f)
                curveToRelative(1.033f, 1.79f, 1.92f, 2.116f, 3.837f, 2.116f)
                horizontalLineToRelative(7.286f)
                curveToRelative(1.917f, 0f, 2.804f, -0.326f, 3.837f, -2.116f)
                lineToRelative(3.803f, -6.584f)
                reflectiveCurveToRelative(0.717f, -0.937f, 0.717f, -2.156f)
                reflectiveCurveToRelative(-0.717f, -2.146f, -0.717f, -2.146f)
                lineToRelative(-3.79f, -6.59f)
                curveToRelative(-1.034f, -1.79f, -1.924f, -2.116f, -3.84f, -2.116f)
                close()
                moveToRelative(0.02f, 2.788f)
                lineToRelative(0.134f, 0.003f)
                horizontalLineToRelative(7f)
                curveToRelative(0.74f, -0.02f, 1.174f, 0.048f, 1.605f, 0.795f)
                lineToRelative(1.116f, 1.932f)
                curveToRelative(0.223f, 0.386f, 0.031f, 0.502f, -0.147f, 0.502f)
                horizontalLineTo(8.97f)
                curveToRelative(-0.282f, 0f, -0.4f, 0.079f, -0.4f, 0.338f)
                verticalLineToRelative(3.102f)
                curveToRelative(0f, 0.258f, 0.118f, 0.337f, 0.4f, 0.337f)
                horizontalLineToRelative(11.379f)
                curveToRelative(0.176f, 0f, 0.757f, 0.145f, 0.756f, 1.016f)
                arcToRelative(1.27f, 1.27f, 0f, false, true, -0.206f, 0.75f)
                lineToRelative(-0.634f, 1.1f)
                curveToRelative(-0.145f, 0.22f, -0.28f, 0.384f, -0.604f, 0.384f)
                horizontalLineTo(8.97f)
                verticalLineToRelative(0.002f)
                curveToRelative(-0.282f, 0f, -0.4f, 0.081f, -0.4f, 0.34f)
                verticalLineToRelative(5.137f)
                curveToRelative(0f, 0.197f, -0.122f, 0.394f, -0.464f, 0.394f)
                curveToRelative(-0.76f, 0f, -1.128f, -0.63f, -1.166f, -0.695f)
                lineToRelative(-2.908f, -5.035f)
                lineToRelative(-0.66f, -1.147f)
                curveToRelative(-0.657f, -1.137f, -0.654f, -1.216f, 0f, -2.35f)
                lineToRelative(2.41f, -4.175f)
                lineToRelative(1.115f, -1.932f)
                curveToRelative(0.405f, -0.7f, 0.811f, -0.805f, 1.471f, -0.798f)
            }
        }.build()
        return _Floorp!!
    }

@Suppress("ObjectPropertyName")
private var _Floorp: ImageVector? = null
