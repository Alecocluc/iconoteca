package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ElectricMeter: ImageVector
    get() {
        if (_ElectricMeter != null) {
            return _ElectricMeter!!
        }
        _ElectricMeter = ImageVector.Builder(
            name = "ElectricMeter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                arcToRelative(9f, 9f, 0f, false, false, -18f, 0f)
                curveToRelative(0f, 3.92f, 2.51f, 7.24f, 6f, 8.48f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.06f)
                arcToRelative(8.262f, 8.262f, 0f, false, false, 2f, 0f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.52f)
                curveToRelative(3.49f, -1.24f, 6f, -4.56f, 6f, -8.48f)
                close()
                moveToRelative(-9f, 7f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                reflectiveCurveToRelative(-3.14f, 7f, -7f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(4.75f, 3f)
                lineToRelative(-3f, 3f)
                lineTo(11f, 14.25f)
                lineTo(9.75f, 15.5f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(3f, -3f)
                lineTo(13f, 12.75f)
                lineToRelative(1.25f, -1.25f)
                close()
            }
        }.build()
        return _ElectricMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricMeter: ImageVector? = null
