package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Surfing: ImageVector
    get() {
        if (_Surfing != null) {
            return _Surfing!!
        }
        _Surfing = ImageVector.Builder(
            name = "Surfing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 1.5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveTo(22f, 22f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                curveToRelative(-1.03f, 0f, -2.05f, -0.25f, -3f, -0.75f)
                arcToRelative(6.36f, 6.36f, 0f, false, true, -6.09f, -0.05f)
                curveToRelative(-1.79f, 0.87f, -3.92f, 0.98f, -5.58f, -0.14f)
                curveTo(5.3f, 22.69f, 4.15f, 23f, 3f, 23f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                curveToRelative(0.87f, 0f, 1.73f, -0.24f, 2.53f, -0.7f)
                curveToRelative(0.29f, -0.16f, 0.65f, -0.17f, 0.94f, 0f)
                curveToRelative(1.59f, 0.9f, 3.48f, 0.9f, 5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.94f, 0f)
                curveToRelative(1.59f, 0.9f, 3.48f, 0.9f, 5.06f, 0f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.94f, 0f)
                curveToRelative(0.8f, 0.46f, 1.66f, 0.7f, 2.53f, 0.7f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveTo(8.04f, 18.86f)
                curveToRelative(0.31f, 0.09f, 0.63f, 0.14f, 0.96f, 0.14f)
                curveToRelative(0.9f, 0f, 1.72f, -0.37f, 2.39f, -0.91f)
                curveToRelative(0.35f, -0.28f, 0.87f, -0.28f, 1.22f, 0f)
                curveToRelative(0.67f, 0.54f, 1.49f, 0.91f, 2.39f, 0.91f)
                reflectiveCurveToRelative(1.72f, -0.37f, 2.39f, -0.91f)
                curveToRelative(0.03f, -0.03f, 0.07f, -0.05f, 0.11f, -0.07f)
                curveToRelative(-0.46f, -0.39f, -0.97f, -0.79f, -1.5f, -1.17f)
                verticalLineToRelative(-2.87f)
                curveToRelative(0f, -0.61f, -0.28f, -1.19f, -0.77f, -1.57f)
                lineTo(12.17f, 10f)
                lineToRelative(2.25f, -1.52f)
                arcToRelative(7.02f, 7.02f, 0f, false, false, 4.93f, 3.43f)
                curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1f)
                curveToRelative(0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f)
                arcToRelative(5.005f, 5.005f, 0f, false, true, -3.51f, -2.46f)
                lineToRelative(-0.88f, -1.55f)
                curveToRelative(-0.29f, -0.52f, -0.77f, -0.8f, -1.22f, -0.89f)
                lineToRelative(-4.73f, -0.88f)
                curveToRelative(-0.52f, -0.1f, -1.06f, 0.02f, -1.5f, 0.32f)
                lineTo(5.82f, 5.83f)
                curveToRelative(-0.45f, 0.32f, -0.57f, 0.94f, -0.26f, 1.39f)
                curveToRelative(0.32f, 0.46f, 0.94f, 0.58f, 1.4f, 0.27f)
                lineToRelative(1.99f, -1.37f)
                lineToRelative(2f, 0.37f)
                lineTo(8.8f, 7.94f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.77f, 1.79f)
                lineToRelative(0.52f, 3.1f)
                curveToRelative(-1.42f, -0.52f, -2.72f, -0.83f, -3.7f, -0.83f)
                curveToRelative(-0.84f, 0f, -1.85f, 0.25f, -1.85f, 1.28f)
                curveToRelative(0f, 1.44f, 2.19f, 3.62f, 5.04f, 5.58f)
                close()
                moveTo(14f, 14f)
                verticalLineToRelative(1.5f)
                curveToRelative(-0.78f, -0.48f, -2.34f, -1.33f, -3.26f, -1.75f)
                lineToRelative(-0.44f, -2.65f)
                lineTo(14f, 14f)
                close()
            }
        }.build()
        return _Surfing!!
    }

@Suppress("ObjectPropertyName")
private var _Surfing: ImageVector? = null
