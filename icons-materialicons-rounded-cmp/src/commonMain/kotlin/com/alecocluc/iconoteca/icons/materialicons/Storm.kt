package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Storm: ImageVector
    get() {
        if (_Storm != null) {
            return _Storm!!
        }
        _Storm = ImageVector.Builder(
            name = "Storm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.93f, 8f)
                curveTo(16.72f, 4.18f, 11.82f, 2.87f, 8f, 5.07f)
                curveToRelative(-1.41f, 0.82f, -2.48f, 2f, -3.16f, 3.37f)
                curveToRelative(-0.1f, -1.75f, 0.1f, -3.5f, 0.59f, -5.17f)
                arcTo(0.992f, 0.992f, 0f, false, false, 4.48f, 2f)
                horizontalLineToRelative(-0.01f)
                curveToRelative(-0.43f, 0f, -0.83f, 0.28f, -0.95f, 0.7f)
                curveToRelative(-1.28f, 4.31f, -0.87f, 9.11f, 1.55f, 13.3f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 4.86f, 3.72f)
                curveToRelative(1.98f, 0.53f, 4.16f, 0.31f, 6.07f, -0.79f)
                curveToRelative(1.41f, -0.82f, 2.48f, -2f, 3.16f, -3.37f)
                curveToRelative(0.1f, 1.75f, -0.09f, 3.5f, -0.58f, 5.18f)
                curveToRelative(-0.18f, 0.63f, 0.29f, 1.26f, 0.95f, 1.26f)
                curveToRelative(0.44f, 0f, 0.83f, -0.28f, 0.95f, -0.7f)
                curveToRelative(1.27f, -4.31f, 0.87f, -9.11f, -1.55f, -13.3f)
                close()
                moveTo(15f, 17.2f)
                arcTo(6.012f, 6.012f, 0f, false, true, 6.8f, 15f)
                curveToRelative(-0.11f, -0.2f, -0.21f, -0.4f, -0.3f, -0.6f)
                curveToRelative(-1.2f, -2.76f, -0.17f, -6.06f, 2.5f, -7.6f)
                curveToRelative(2.86f, -1.65f, 6.54f, -0.67f, 8.2f, 2.2f)
                curveToRelative(0.11f, 0.2f, 0.21f, 0.4f, 0.3f, 0.6f)
                curveToRelative(1.2f, 2.76f, 0.17f, 6.06f, -2.5f, 7.6f)
                close()
                moveTo(12f, 10f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                moveToRelative(0f, -2f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
            }
        }.build()
        return _Storm!!
    }

@Suppress("ObjectPropertyName")
private var _Storm: ImageVector? = null
