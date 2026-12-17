package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FlightLand: ImageVector
    get() {
        if (_FlightLand != null) {
            return _FlightLand!!
        }
        _FlightLand = ImageVector.Builder(
            name = "FlightLand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 19f)
                horizontalLineToRelative(-17f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveTo(3.51f, 11.61f)
                lineToRelative(15.83f, 4.24f)
                curveToRelative(0.8f, 0.21f, 1.62f, -0.26f, 1.84f, -1.06f)
                curveToRelative(0.21f, -0.8f, -0.26f, -1.62f, -1.06f, -1.84f)
                lineToRelative(-5.31f, -1.42f)
                lineToRelative(-2.58f, -8.45f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, -0.75f, -0.73f)
                curveToRelative(-0.68f, -0.18f, -1.35f, 0.33f, -1.35f, 1.04f)
                verticalLineToRelative(6.88f)
                lineTo(5.15f, 8.95f)
                lineTo(4.4f, 7.09f)
                arcToRelative(0.991f, 0.991f, 0f, false, false, -0.67f, -0.59f)
                lineToRelative(-0.33f, -0.09f)
                arcToRelative(0.495f, 0.495f, 0f, false, false, -0.63f, 0.48f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.46f, 0.3f, 0.85f, 0.74f, 0.97f)
                close()
            }
        }.build()
        return _FlightLand!!
    }

@Suppress("ObjectPropertyName")
private var _FlightLand: ImageVector? = null
