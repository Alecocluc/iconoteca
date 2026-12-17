package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.N: ImageVector
    get() {
        if (_N != null) {
            return _N!!
        }
        _N = ImageVector.Builder(
            name = "N",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.1f, 33.9f)
                curveToRelative(12.7f, -4.6f, 26.9f, -0.7f, 35.5f, 9.6f)
                lineTo(320f, 359.6f)
                lineTo(320f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 13.5f, -8.4f, 25.5f, -21.1f, 30.1f)
                reflectiveCurveToRelative(-26.9f, 0.7f, -35.5f, -9.6f)
                lineTo(64f, 152.4f)
                lineTo(64f, 448f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineTo(0f, 64f)
                curveTo(0f, 50.5f, 8.4f, 38.5f, 21.1f, 33.9f)
                close()
            }
        }.build()
        return _N!!
    }

@Suppress("ObjectPropertyName")
private var _N: ImageVector? = null
