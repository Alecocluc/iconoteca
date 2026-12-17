package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Timelapse: ImageVector
    get() {
        if (_Timelapse != null) {
            return _Timelapse!!
        }
        _Timelapse = ImageVector.Builder(
            name = "Timelapse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 3.99f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(4.25f, 12.24f)
                curveToRelative(-2.35f, 2.34f, -6.15f, 2.34f, -8.49f, 0f)
                lineTo(12f, 11.99f)
                verticalLineToRelative(-6f)
                curveToRelative(1.54f, 0f, 3.07f, 0.59f, 4.24f, 1.76f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 0.01f, 8.48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.24f, 7.75f)
                arcTo(5.974f, 5.974f, 0f, false, false, 12f, 5.99f)
                verticalLineToRelative(6f)
                lineToRelative(-4.24f, 4.24f)
                curveToRelative(2.34f, 2.34f, 6.14f, 2.34f, 8.49f, 0f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, -0.01f, -8.48f)
                close()
                moveTo(12f, 1.99f)
                curveToRelative(-5.52f, 0f, -10f, 4.48f, -10f, 10f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveToRelative(-4.48f, -10f, -10f, -10f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _Timelapse!!
    }

@Suppress("ObjectPropertyName")
private var _Timelapse: ImageVector? = null
