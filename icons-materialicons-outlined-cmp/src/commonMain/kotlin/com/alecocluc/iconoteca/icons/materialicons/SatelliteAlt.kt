package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SatelliteAlt: ImageVector
    get() {
        if (_SatelliteAlt != null) {
            return _SatelliteAlt!!
        }
        _SatelliteAlt = ImageVector.Builder(
            name = "SatelliteAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14f)
                horizontalLineToRelative(2f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, 9f)
                verticalLineToRelative(-2f)
                curveToRelative(3.87f, 0f, 7f, -3.13f, 7f, -7f)
                close()
                moveToRelative(-7f, 3f)
                verticalLineToRelative(2f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                close()
                moveTo(18.26f, 0.59f)
                lineToRelative(3.54f, 3.54f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(-3.18f, 3.18f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                lineTo(14.55f, 8.9f)
                lineToRelative(-0.71f, 0.7f)
                lineToRelative(1.24f, 1.24f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(-1.41f, 1.41f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                lineTo(9.6f, 13.84f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(1.24f, 1.24f)
                curveToRelative(0.78f, 0.78f, 0.78f, 2.05f, 0f, 2.83f)
                lineTo(6.95f, 21.8f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                lineTo(0.58f, 18.26f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                lineToRelative(3.18f, -3.18f)
                curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0f)
                lineToRelative(1.24f, 1.24f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.24f, -1.23f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                lineTo(8.72f, 7.3f)
                curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0f)
                lineToRelative(1.24f, 1.24f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.25f, -1.23f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                lineTo(15.43f, 0.59f)
                curveToRelative(0.79f, -0.79f, 2.05f, -0.79f, 2.83f, 0f)
                close()
                moveToRelative(-15.2f, 15.2f)
                lineTo(2f, 16.85f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-3.54f, -3.54f)
                close()
                moveToRelative(2.12f, -2.12f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-3.54f, -3.54f)
                close()
                moveToRelative(4.95f, -4.95f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-3.54f, -3.54f)
                close()
                moveToRelative(4.6f, -4.6f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-3.54f, -3.54f)
                close()
                moveTo(16.85f, 2f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.06f, -1.06f)
                lineTo(16.85f, 2f)
                close()
            }
        }.build()
        return _SatelliteAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SatelliteAlt: ImageVector? = null
