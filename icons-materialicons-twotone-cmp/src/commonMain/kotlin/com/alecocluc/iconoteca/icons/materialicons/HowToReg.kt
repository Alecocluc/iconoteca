package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HowToReg: ImageVector
    get() {
        if (_HowToReg != null) {
            return _HowToReg!!
        }
        _HowToReg = ImageVector.Builder(
            name = "HowToReg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 18f)
                horizontalLineToRelative(4.99f)
                lineTo(9f, 17f)
                lineToRelative(0.93f, -0.94f)
                curveTo(7.55f, 16.33f, 5.2f, 17.37f, 5f, 18f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-1f, 12f)
                horizontalLineTo(5f)
                curveToRelative(0.2f, -0.63f, 2.55f, -1.67f, 4.93f, -1.94f)
                horizontalLineToRelative(0.03f)
                lineToRelative(0.46f, -0.45f)
                lineTo(12f, 14.06f)
                arcToRelative(9.34f, 9.34f, 0f, false, false, -1f, -0.06f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(10.6f, -5.5f)
                lineToRelative(-5.13f, 5.17f)
                lineToRelative(-2.07f, -2.08f)
                lineTo(12f, 17f)
                lineToRelative(3.47f, 3.5f)
                lineTo(22f, 13.91f)
                close()
            }
        }.build()
        return _HowToReg!!
    }

@Suppress("ObjectPropertyName")
private var _HowToReg: ImageVector? = null
