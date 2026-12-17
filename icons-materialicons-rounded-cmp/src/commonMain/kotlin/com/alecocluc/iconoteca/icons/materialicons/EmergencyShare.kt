package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EmergencyShare: ImageVector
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
                curveToRelative(0f, 2.35f, 1.78f, 5.11f, 5.34f, 8.27f)
                curveToRelative(0.37f, 0.33f, 0.95f, 0.33f, 1.33f, 0f)
                curveTo(16.22f, 20.25f, 18f, 17.5f, 18f, 15.15f)
                curveTo(18f, 11.41f, 15.15f, 9f, 12f, 9f)
                close()
                moveToRelative(0f, 7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(4.18f, -9.68f)
                curveToRelative(-0.35f, 0.35f, -0.89f, 0.38f, -1.3f, 0.09f)
                curveTo(14.07f, 6.34f, 13.07f, 6f, 12f, 6f)
                reflectiveCurveToRelative(-2.07f, 0.34f, -2.88f, 0.91f)
                curveToRelative(-0.41f, 0.28f, -0.95f, 0.26f, -1.3f, -0.09f)
                curveToRelative(-0.43f, -0.43f, -0.39f, -1.15f, 0.09f, -1.5f)
                curveTo(9.06f, 4.49f, 10.48f, 4f, 12f, 4f)
                reflectiveCurveToRelative(2.94f, 0.49f, 4.09f, 1.32f)
                curveToRelative(0.49f, 0.35f, 0.52f, 1.07f, 0.09f, 1.5f)
                close()
                moveTo(4.97f, 3.97f)
                curveToRelative(-0.42f, -0.43f, -0.38f, -1.12f, 0.08f, -1.5f)
                curveTo(6.95f, 0.93f, 9.37f, 0f, 12.01f, 0f)
                curveToRelative(2.64f, 0f, 5.06f, 0.93f, 6.95f, 2.48f)
                curveToRelative(0.46f, 0.38f, 0.5f, 1.07f, 0.08f, 1.49f)
                curveToRelative(-0.36f, 0.36f, -0.93f, 0.39f, -1.32f, 0.07f)
                arcToRelative(9.027f, 9.027f, 0f, false, false, -11.43f, 0f)
                curveToRelative(-0.39f, 0.32f, -0.96f, 0.28f, -1.32f, -0.07f)
                close()
            }
        }.build()
        return _EmergencyShare!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyShare: ImageVector? = null
