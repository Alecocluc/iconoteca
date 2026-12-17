package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.R: ImageVector
    get() {
        if (_R != null) {
            return _R!!
        }
        _R = ImageVector.Builder(
            name = "R",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(95.3f, 0f)
                lineToRelative(102.4f, 146.4f)
                curveToRelative(10.1f, 14.5f, 30.1f, 18f, 44.6f, 7.9f)
                reflectiveCurveToRelative(18f, -30.1f, 7.9f, -44.6f)
                lineTo(230.1f, 309.5f)
                curveTo(282.8f, 288.1f, 320f, 236.4f, 320f, 176f)
                curveTo(320f, 96.5f, 255.5f, 32f, 176f, 32f)
                lineTo(32f, 32f)
                close()
                moveTo(176f, 256f)
                lineToRelative(-112f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(112f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                reflectiveCurveToRelative(-35.8f, 80f, -80f, 80f)
                close()
            }
        }.build()
        return _R!!
    }

@Suppress("ObjectPropertyName")
private var _R: ImageVector? = null
