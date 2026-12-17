package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChevronCircleDown: ImageVector
    get() {
        if (_ChevronCircleDown != null) {
            return _ChevronCircleDown!!
        }
        _ChevronCircleDown = ImageVector.Builder(
            name = "ChevronCircleDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                close()
                moveTo(135f, 241f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(87f, 87f)
                lineToRelative(87f, -87f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineTo(273f, 345f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                lineTo(135f, 241f)
                close()
            }
        }.build()
        return _ChevronCircleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown: ImageVector? = null
