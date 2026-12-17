package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.EmergencyShare: ImageVector
    get() {
        if (_EmergencyShare != null) {
            return _EmergencyShare!!
        }
        _EmergencyShare = ImageVector.Builder(
            name = "EmergencyShare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 9f)
                curveToRelative(-3.15f, 0f, -6f, 2.41f, -6f, 6.15f)
                curveToRelative(0f, 2.49f, 2f, 5.44f, 6f, 8.85f)
                curveToRelative(4f, -3.41f, 6f, -6.36f, 6f, -8.85f)
                curveTo(18f, 11.41f, 15.15f, 9f, 12f, 9f)
                close()
                moveToRelative(0f, 7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(12f, 4f)
                curveToRelative(1.93f, 0f, 3.68f, 0.78f, 4.95f, 2.05f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(5.022f, 5.022f, 0f, false, false, -7.08f, 0f)
                lineTo(7.05f, 6.05f)
                arcTo(6.976f, 6.976f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(7.78f, -0.77f)
                lineToRelative(-1.41f, 1.41f)
                curveTo(16.74f, 3.01f, 14.49f, 2f, 12.01f, 2f)
                reflectiveCurveTo(7.27f, 3.01f, 5.64f, 4.63f)
                lineTo(4.22f, 3.22f)
                curveTo(6.22f, 1.23f, 8.97f, 0f, 12.01f, 0f)
                reflectiveCurveToRelative(5.78f, 1.23f, 7.77f, 3.23f)
                close()
            }
        }.build()
        return _EmergencyShare!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyShare: ImageVector? = null
