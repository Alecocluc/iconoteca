package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WaterDamage: ImageVector
    get() {
        if (_WaterDamage != null) {
            return _WaterDamage!!
        }
        _WaterDamage = ImageVector.Builder(
            name = "WaterDamage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 5.69f)
                lineToRelative(-5f, 4.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-7.81f)
                lineToRelative(-5f, -4.5f)
                close()
                moveTo(12f, 16f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(2f, -4f, 2f, -4f)
                reflectiveCurveToRelative(2f, 2.9f, 2f, 4f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                lineTo(2f, 12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(3f)
                lineTo(12f, 3f)
                close()
                moveTo(7f, 18f)
                verticalLineToRelative(-7.81f)
                lineToRelative(5f, -4.5f)
                lineToRelative(5f, 4.5f)
                verticalLineTo(18f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7f, -4f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(2f, -4f, 2f, -4f)
                reflectiveCurveToRelative(2f, 2.9f, 2f, 4f)
                close()
            }
        }.build()
        return _WaterDamage!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDamage: ImageVector? = null
