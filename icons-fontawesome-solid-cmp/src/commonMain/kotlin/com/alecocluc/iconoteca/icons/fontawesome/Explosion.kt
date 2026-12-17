package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Explosion: ImageVector
    get() {
        if (_Explosion != null) {
            return _Explosion!!
        }
        _Explosion = ImageVector.Builder(
            name = "Explosion",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, -32f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(12.4f, 0f, 22.7f, 9.4f, 23.9f, 21.7f)
                lineTo(293.4f, 291.6f)
                lineTo(467.6f, 11.3f)
                curveToRelative(6.7f, -10.7f, 20.5f, -14.5f, 31.7f, -8.5f)
                reflectiveCurveToRelative(15.8f, 19.5f, 10.6f, 31f)
                lineTo(372.8f, 338.6f)
                curveToRelative(2.2f, 2.3f, 4.3f, 4.7f, 6.3f, 7.1f)
                lineToRelative(97.2f, -54.7f)
                curveToRelative(10.5f, -5.9f, 23.6f, -3.1f, 30.9f, 6.4f)
                reflectiveCurveToRelative(6.3f, 23f, -2.2f, 31.5f)
                lineToRelative(-87f, 87f)
                lineToRelative(-71.4f, 0f)
                curveToRelative(-13.2f, -37.3f, -48.7f, -64f, -90.5f, -64f)
                reflectiveCurveToRelative(-77.4f, 26.7f, -90.5f, 64f)
                lineToRelative(-79.6f, 0f)
                lineToRelative(-75.5f, -52.3f)
                curveTo(0.6f, 357f, -2.8f, 344.1f, 2.4f, 333.5f)
                reflectiveCurveToRelative(17.4f, -15.9f, 28.7f, -12.4f)
                lineToRelative(97.2f, 30.4f)
                curveToRelative(3f, -3.9f, 6.1f, -7.6f, 9.4f, -11.3f)
                lineTo(75.4f, 236.3f)
                curveToRelative(-6.1f, -10.1f, -3.9f, -23.1f, 5.1f, -30.7f)
                reflectiveCurveToRelative(22.2f, -7.5f, 31.1f, 0.1f)
                lineTo(214f, 293.6f)
                curveToRelative(1.5f, -0.4f, 3f, -0.8f, 4.5f, -1.1f)
                lineToRelative(13.6f, -142.7f)
                curveToRelative(1.2f, -12.3f, 11.5f, -21.7f, 23.9f, -21.7f)
                close()
                moveTo(32f, 464f)
                lineToRelative(456f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                close()
            }
        }.build()
        return _Explosion!!
    }

@Suppress("ObjectPropertyName")
private var _Explosion: ImageVector? = null
