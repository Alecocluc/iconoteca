package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ElectricScooter: ImageVector
    get() {
        if (_ElectricScooter != null) {
            return _ElectricScooter!!
        }
        _ElectricScooter = ImageVector.Builder(
            name = "ElectricScooter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.82f, 16f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                horizontalLineToRelative(0.74f)
                lineToRelative(-1.9f, -8.44f)
                arcTo(2.009f, 2.009f, 0f, false, false, 15.89f, 1f)
                horizontalLineTo(13f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.89f)
                lineToRelative(1.4f, 6.25f)
                horizontalLineToRelative(-0.01f)
                arcTo(6.008f, 6.008f, 0f, false, false, 13.09f, 14f)
                horizontalLineTo(7.82f)
                arcToRelative(2.996f, 2.996f, 0f, false, false, -3.42f, -1.94f)
                curveToRelative(-1.18f, 0.23f, -2.13f, 1.2f, -2.35f, 2.38f)
                arcTo(3.002f, 3.002f, 0f, false, false, 5f, 18f)
                curveToRelative(1.3f, 0f, 2.4f, -0.84f, 2.82f, -2f)
                close()
                moveTo(5f, 16f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(-8f, 4f)
                horizontalLineTo(7f)
                lineToRelative(6f, 3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                lineToRelative(-6f, -3f)
                close()
            }
        }.build()
        return _ElectricScooter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricScooter: ImageVector? = null
