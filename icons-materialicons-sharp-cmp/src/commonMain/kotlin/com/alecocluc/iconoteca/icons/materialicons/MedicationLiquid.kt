package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.MedicationLiquid: ImageVector
    get() {
        if (_MedicationLiquid != null) {
            return _MedicationLiquid!!
        }
        _MedicationLiquid = ImageVector.Builder(
            name = "MedicationLiquid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(4.5f, 14.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(15f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(12f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 13f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(6f, -13f)
                curveToRelative(-1.68f, 0f, -3f, 1.76f, -3f, 4f)
                curveToRelative(0f, 1.77f, 0.83f, 3.22f, 2f, 3.76f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6.24f)
                curveToRelative(1.17f, -0.54f, 2f, -1.99f, 2f, -3.76f)
                curveToRelative(0f, -2.24f, -1.32f, -4f, -3f, -4f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-0.41f, 0f, -1f, -0.78f, -1f, -2f)
                reflectiveCurveToRelative(0.59f, -2f, 1f, -2f)
                reflectiveCurveToRelative(1f, 0.78f, 1f, 2f)
                reflectiveCurveToRelative(-0.59f, 2f, -1f, 2f)
                close()
            }
        }.build()
        return _MedicationLiquid!!
    }

@Suppress("ObjectPropertyName")
private var _MedicationLiquid: ImageVector? = null
