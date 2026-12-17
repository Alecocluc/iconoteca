package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseCrack: ImageVector
    get() {
        if (_HouseCrack != null) {
            return _HouseCrack!!
        }
        _HouseCrack = ImageVector.Builder(
            name = "HouseCrack",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(277.8f, 8.6f)
                curveToRelative(-12.3f, -11.4f, -31.3f, -11.4f, -43.5f, 0f)
                lineToRelative(-224f, 208f)
                curveToRelative(-9.6f, 9f, -12.8f, 22.9f, -8f, 35.1f)
                reflectiveCurveTo(18.8f, 272f, 32f, 272f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(86.4f, 0f)
                lineToRelative(-31.3f, -52.2f)
                curveToRelative(-4.1f, -6.8f, -2.6f, -15.5f, 3.5f, -20.5f)
                lineTo(256f, 368f)
                lineTo(195.8f, 285.2f)
                curveToRelative(-10.9f, -15f, 8.2f, -33.5f, 22.8f, -22f)
                lineToRelative(117.9f, 92.6f)
                curveToRelative(8f, 6.3f, 8.2f, 18.4f, 0.4f, 24.9f)
                lineTo(256f, 448f)
                lineTo(294.4f, 512f)
                lineTo(400f, 512f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(16f, 0f)
                curveToRelative(13.2f, 0f, 25f, -8.1f, 29.8f, -20.3f)
                reflectiveCurveToRelative(1.6f, -26.2f, -8f, -35.1f)
                lineToRelative(-224f, -208f)
                close()
            }
        }.build()
        return _HouseCrack!!
    }

@Suppress("ObjectPropertyName")
private var _HouseCrack: ImageVector? = null
