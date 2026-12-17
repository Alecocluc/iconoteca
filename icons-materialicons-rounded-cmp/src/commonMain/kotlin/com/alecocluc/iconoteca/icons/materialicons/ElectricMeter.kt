package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ElectricMeter: ImageVector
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
                moveTo(11.73f, 2f)
                curveTo(7.05f, 2.14f, 3.15f, 6.03f, 3f, 10.71f)
                curveToRelative(-0.13f, 4.04f, 2.42f, 7.5f, 6f, 8.77f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.06f)
                arcToRelative(8.262f, 8.262f, 0f, false, false, 2f, 0f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.53f)
                curveToRelative(3.49f, -1.24f, 6f, -4.57f, 6f, -8.47f)
                curveToRelative(0f, -5.05f, -4.18f, -9.15f, -9.27f, -9f)
                close()
                moveToRelative(1.81f, 12.71f)
                lineTo(12f, 16.25f)
                curveToRelative(-0.41f, 0.41f, -1.09f, 0.41f, -1.5f, 0f)
                curveToRelative(-0.41f, -0.41f, -0.41f, -1.09f, 0f, -1.5f)
                lineToRelative(0.5f, -0.5f)
                lineToRelative(-0.54f, -0.54f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineTo(12f, 10.75f)
                curveToRelative(0.41f, -0.41f, 1.09f, -0.41f, 1.5f, 0f)
                curveToRelative(0.41f, 0.41f, 0.41f, 1.09f, 0f, 1.5f)
                lineToRelative(-0.5f, 0.5f)
                lineToRelative(0.54f, 0.54f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.03f, 0f, 1.42f)
                close()
                moveTo(15f, 9f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _ElectricMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricMeter: ImageVector? = null
