package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Flask: ImageVector
    get() {
        if (_Flask != null) {
            return _Flask!!
        }
        _Flask = ImageVector.Builder(
            name = "Flask",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 0f)
                lineTo(128f, 0f)
                curveTo(110.3f, 0f, 96f, 14.3f, 96f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineTo(128f, 215.5f)
                lineTo(7.5f, 426.3f)
                curveTo(2.6f, 435f, 0f, 444.7f, 0f, 454.7f)
                curveTo(0f, 486.4f, 25.6f, 512f, 57.3f, 512f)
                lineToRelative(333.4f, 0f)
                curveToRelative(31.6f, 0f, 57.3f, -25.6f, 57.3f, -57.3f)
                curveToRelative(0f, -10f, -2.6f, -19.8f, -7.5f, -28.4f)
                lineTo(320f, 215.5f)
                lineTo(320f, 64f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveTo(337.7f, 0f, 320f, 0f)
                lineTo(288f, 0f)
                close()
                moveTo(192f, 215.5f)
                lineToRelative(0f, -151.5f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 151.5f)
                curveToRelative(0f, 11.1f, 2.9f, 22.1f, 8.4f, 31.8f)
                lineToRelative(41.6f, 72.7f)
                lineToRelative(-164f, 0f)
                lineToRelative(41.6f, -72.7f)
                curveToRelative(5.5f, -9.7f, 8.4f, -20.6f, 8.4f, -31.8f)
                close()
            }
        }.build()
        return _Flask!!
    }

@Suppress("ObjectPropertyName")
private var _Flask: ImageVector? = null
