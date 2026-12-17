package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HdrAuto: ImageVector
    get() {
        if (_HdrAuto != null) {
            return _HdrAuto!!
        }
        _HdrAuto = ImageVector.Builder(
            name = "HdrAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12.04f, 8.04f)
                horizontalLineToRelative(-0.09f)
                lineToRelative(-1.6f, 4.55f)
                horizontalLineToRelative(3.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.41f, 0f, -8f, 3.59f, -8f, 8f)
                reflectiveCurveToRelative(3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
                moveToRelative(3.21f, 13f)
                lineToRelative(-0.98f, -2.81f)
                horizontalLineTo(9.78f)
                lineToRelative(-1f, 2.81f)
                horizontalLineToRelative(-1.9f)
                lineToRelative(4.13f, -11f)
                horizontalLineToRelative(1.97f)
                lineToRelative(4.13f, 11f)
                horizontalLineToRelative(-1.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.01f, 6f)
                lineTo(6.88f, 17f)
                horizontalLineToRelative(1.9f)
                lineToRelative(1f, -2.81f)
                horizontalLineToRelative(4.44f)
                lineToRelative(0.99f, 2.81f)
                horizontalLineToRelative(1.9f)
                lineTo(12.98f, 6f)
                horizontalLineToRelative(-1.97f)
                close()
                moveToRelative(-0.66f, 6.59f)
                lineToRelative(1.6f, -4.55f)
                horizontalLineToRelative(0.09f)
                lineToRelative(1.6f, 4.55f)
                horizontalLineToRelative(-3.29f)
                close()
            }
        }.build()
        return _HdrAuto!!
    }

@Suppress("ObjectPropertyName")
private var _HdrAuto: ImageVector? = null
