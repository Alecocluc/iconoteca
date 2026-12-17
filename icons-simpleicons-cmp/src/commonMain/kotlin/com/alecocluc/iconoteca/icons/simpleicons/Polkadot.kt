package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Polkadot: ImageVector
    get() {
        if (_Polkadot != null) {
            return _Polkadot!!
        }
        _Polkadot = ImageVector.Builder(
            name = "Polkadot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(2.39f, 0f, 4.328f, 1.127f, 4.328f, 2.517f)
                reflectiveCurveTo(14.39f, 5.034f, 12f, 5.034f)
                reflectiveCurveTo(7.672f, 3.907f, 7.672f, 2.517f)
                reflectiveCurveTo(9.61f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 18.966f)
                curveToRelative(2.39f, 0f, 4.328f, 1.127f, 4.328f, 2.517f)
                reflectiveCurveTo(14.39f, 24f, 12f, 24f)
                reflectiveCurveToRelative(-4.328f, -1.127f, -4.328f, -2.517f)
                reflectiveCurveTo(9.61f, 18.966f, 12f, 18.966f)
                close()
                moveTo(1.606f, 6f)
                curveTo(2.8f, 3.93f, 4.747f, 2.816f, 5.952f, 3.511f)
                reflectiveCurveToRelative(1.212f, 2.937f, 0.017f, 5.007f)
                reflectiveCurveTo(2.828f, 11.7f, 1.624f, 11.007f)
                reflectiveCurveTo(0.411f, 8.07f, 1.606f, 6f)
                close()
                moveToRelative(16.427f, 9.483f)
                curveToRelative(1.2f, -2.07f, 3.139f, -3.184f, 4.343f, -2.489f)
                reflectiveCurveToRelative(1.211f, 2.936f, 0.016f, 5.006f)
                reflectiveCurveToRelative(-3.14f, 3.185f, -4.344f, 2.49f)
                reflectiveCurveTo(16.837f, 17.553f, 18.033f, 15.483f)
                close()
                moveTo(1.624f, 12.993f)
                curveToRelative(1.205f, -0.7f, 3.15f, 0.419f, 4.346f, 2.489f)
                reflectiveCurveToRelative(1.187f, 4.311f, -0.018f, 5.007f)
                reflectiveCurveTo(2.8f, 20.07f, 1.607f, 18f)
                reflectiveCurveTo(0.42f, 13.689f, 1.624f, 12.993f)
                close()
                moveTo(18.049f, 3.512f)
                curveToRelative(1.2f, -0.695f, 3.149f, 0.419f, 4.344f, 2.489f)
                reflectiveCurveToRelative(1.188f, 4.311f, -0.016f, 5.007f)
                reflectiveCurveToRelative(-3.148f, -0.42f, -4.343f, -2.49f)
                reflectiveCurveTo(16.846f, 4.207f, 18.049f, 3.512f)
                close()
            }
        }.build()
        return _Polkadot!!
    }

@Suppress("ObjectPropertyName")
private var _Polkadot: ImageVector? = null
