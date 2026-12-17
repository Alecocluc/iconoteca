package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FireExtinguisher: ImageVector
    get() {
        if (_FireExtinguisher != null) {
            return _FireExtinguisher!!
        }
        _FireExtinguisher = ImageVector.Builder(
            name = "FireExtinguisher",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 32f)
                curveToRelative(0f, -9.6f, -4.3f, -18.7f, -11.7f, -24.7f)
                reflectiveCurveTo(483.1f, -1.3f, 473.7f, 0.6f)
                lineToRelative(-160f, 32f)
                curveTo(301.5f, 35.1f, 292f, 44.3f, 289f, 56f)
                lineToRelative(-65f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(160f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 28.4f)
                curveToRelative(-55.3f, 12.3f, -101.3f, 49.5f, -125.5f, 99.1f)
                curveToRelative(-5.8f, 11.9f, -0.9f, 26.3f, 11.1f, 32.1f)
                reflectiveCurveToRelative(26.3f, 0.9f, 32.1f, -11.1f)
                curveTo(62f, 146.9f, 91.8f, 121.1f, 128f, 110f)
                lineToRelative(0f, 28.8f)
                curveToRelative(-37.8f, 18f, -64f, 56.5f, -64f, 101.2f)
                lineToRelative(0f, 128f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -44.7f, -26.2f, -83.2f, -64f, -101.2f)
                lineToRelative(0f, -34.8f)
                lineToRelative(65f, 0f)
                curveToRelative(3f, 11.7f, 12.5f, 20.9f, 24.7f, 23.4f)
                lineToRelative(160f, 32f)
                curveToRelative(9.4f, 1.9f, 19.1f, -0.6f, 26.6f, -6.6f)
                reflectiveCurveTo(512f, 137.6f, 512f, 128f)
                lineToRelative(0f, -96f)
                close()
                moveTo(288f, 448f)
                lineToRelative(0f, -32f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(96f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
