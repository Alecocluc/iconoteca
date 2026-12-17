package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LaptopMac: ImageVector
    get() {
        if (_LaptopMac != null) {
            return _LaptopMac!!
        }
        _LaptopMac = ImageVector.Builder(
            name = "LaptopMac",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 18f)
                lineToRelative(1.99f, -2f)
                lineTo(22f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(13f)
                lineToRelative(2f, 2f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(11f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                close()
                moveToRelative(8f, 14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _LaptopMac!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopMac: ImageVector? = null
