package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DisabledVisible: ImageVector
    get() {
        if (_DisabledVisible != null) {
            return _DisabledVisible!!
        }
        _DisabledVisible = ImageVector.Builder(
            name = "DisabledVisible",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 15f)
                curveToRelative(-1.95f, 0f, -3.76f, 0.98f, -4.75f, 2.5f)
                curveToRelative(0.99f, 1.52f, 2.8f, 2.5f, 4.75f, 2.5f)
                reflectiveCurveToRelative(3.76f, -0.98f, 4.75f, -2.5f)
                curveToRelative(-0.99f, -1.52f, -2.8f, -2.5f, -4.75f, -2.5f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(16.17f, 16f, 17f, 16f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(17.83f, 19f, 17f, 19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 15f)
                curveToRelative(1.95f, 0f, 3.76f, 0.98f, 4.75f, 2.5f)
                curveToRelative(-0.99f, 1.52f, -2.8f, 2.5f, -4.75f, 2.5f)
                reflectiveCurveToRelative(-3.76f, -0.98f, -4.75f, -2.5f)
                curveToRelative(0.99f, -1.52f, 2.8f, -2.5f, 4.75f, -2.5f)
                close()
                moveToRelative(0f, -2f)
                curveToRelative(-3.18f, 0f, -5.9f, 1.87f, -7f, 4.5f)
                curveToRelative(1.1f, 2.63f, 3.82f, 4.5f, 7f, 4.5f)
                reflectiveCurveToRelative(5.9f, -1.87f, 7f, -4.5f)
                curveToRelative(-1.1f, -2.63f, -3.82f, -4.5f, -7f, -4.5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(16.17f, 16f, 17f, 16f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(17.83f, 19f, 17f, 19f)
                close()
                moveToRelative(4.99f, -6.66f)
                curveToRelative(0.01f, -0.11f, 0.01f, -0.23f, 0.01f, -0.34f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                reflectiveCurveTo(2f, 6.48f, 2f, 12f)
                curveToRelative(0f, 5.17f, 3.93f, 9.43f, 8.96f, 9.95f)
                arcToRelative(9.343f, 9.343f, 0f, false, true, -2.32f, -2.68f)
                arcTo(8.01f, 8.01f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -1.85f, 0.63f, -3.55f, 1.69f, -4.9f)
                lineToRelative(5.66f, 5.66f)
                curveToRelative(0.56f, -0.4f, 1.17f, -0.73f, 1.82f, -1f)
                lineTo(7.1f, 5.69f)
                arcTo(7.902f, 7.902f, 0f, false, true, 12f, 4f)
                curveToRelative(4.24f, 0f, 7.7f, 3.29f, 7.98f, 7.45f)
                curveToRelative(0.71f, 0.22f, 1.39f, 0.52f, 2.01f, 0.89f)
                close()
            }
        }.build()
        return _DisabledVisible!!
    }

@Suppress("ObjectPropertyName")
private var _DisabledVisible: ImageVector? = null
