package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ElectricMeter: ImageVector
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
                moveTo(12f, 2f)
                curveToRelative(-4.96f, 0f, -9f, 4.04f, -9f, 9f)
                curveToRelative(0f, 3.91f, 2.51f, 7.24f, 6f, 8.47f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.06f)
                arcToRelative(8.262f, 8.262f, 0f, false, false, 2f, 0f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.53f)
                curveToRelative(3.49f, -1.24f, 6f, -4.57f, 6f, -8.47f)
                curveToRelative(0f, -4.96f, -4.04f, -9f, -9f, -9f)
                close()
                moveToRelative(2.25f, 12f)
                lineToRelative(-3f, 3f)
                lineToRelative(-1.5f, -1.5f)
                lineTo(11f, 14.25f)
                lineTo(9.75f, 13f)
                lineToRelative(3f, -3f)
                lineToRelative(1.5f, 1.5f)
                lineTo(13f, 12.75f)
                lineTo(14.25f, 14f)
                close()
                moveTo(16f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _ElectricMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricMeter: ImageVector? = null
