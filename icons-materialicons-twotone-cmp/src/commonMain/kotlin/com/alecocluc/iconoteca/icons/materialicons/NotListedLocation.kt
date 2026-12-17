package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NotListedLocation: ImageVector
    get() {
        if (_NotListedLocation != null) {
            return _NotListedLocation!!
        }
        _NotListedLocation = ImageVector.Builder(
            name = "NotListedLocation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18.5f, 10.2f)
                curveToRelative(0f, 2.57f, -2.1f, 5.79f, -6.16f, 9.51f)
                lineToRelative(-0.34f, 0.3f)
                lineToRelative(-0.34f, -0.31f)
                curveTo(7.6f, 15.99f, 5.5f, 12.77f, 5.5f, 10.2f)
                curveToRelative(0f, -3.84f, 2.82f, -6.7f, 6.5f, -6.7f)
                reflectiveCurveToRelative(6.5f, 2.85f, 6.5f, 6.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.01f, 16f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -0.71f, -0.29f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.29f, -0.71f)
                curveToRelative(-0.01f, -0.55f, 0.43f, -0.99f, 0.98f, -1f)
                horizontalLineToRelative(0.02f)
                curveToRelative(0.28f, 0f, 0.51f, 0.1f, 0.71f, 0.29f)
                curveToRelative(0.18f, 0.19f, 0.28f, 0.43f, 0.28f, 0.7f)
                reflectiveCurveToRelative(-0.1f, 0.51f, -0.29f, 0.71f)
                reflectiveCurveToRelative(-0.43f, 0.3f, -0.7f, 0.3f)
                close()
                moveToRelative(-0.88f, -3.66f)
                curveToRelative(0f, -0.45f, 0.1f, -0.84f, 0.29f, -1.16f)
                curveToRelative(0.19f, -0.33f, 0.53f, -0.7f, 1f, -1.12f)
                curveToRelative(0.28f, -0.25f, 0.48f, -0.47f, 0.61f, -0.66f)
                reflectiveCurveToRelative(0.19f, -0.4f, 0.19f, -0.64f)
                curveToRelative(0f, -0.29f, -0.11f, -0.53f, -0.32f, -0.74f)
                curveToRelative(-0.21f, -0.2f, -0.5f, -0.3f, -0.85f, -0.3f)
                curveToRelative(-0.37f, 0f, -0.74f, 0.1f, -0.96f, 0.3f)
                curveToRelative(-0.21f, 0.2f, -0.4f, 0.45f, -0.4f, 0.98f)
                horizontalLineTo(9f)
                curveToRelative(0f, -1.01f, 0.46f, -1.73f, 0.97f, -2.21f)
                curveTo(10.53f, 6.28f, 11.25f, 6f, 12f, 6f)
                curveToRelative(0.59f, 0f, 1.11f, 0.12f, 1.57f, 0.35f)
                curveToRelative(0.88f, 0.43f, 1.43f, 1.33f, 1.43f, 2.31f)
                curveToRelative(0f, 0.49f, -0.1f, 0.9f, -0.31f, 1.25f)
                reflectiveCurveToRelative(-0.48f, 0.71f, -0.89f, 1.09f)
                curveToRelative(-0.32f, 0.3f, -0.53f, 0.56f, -0.65f, 0.77f)
                reflectiveCurveToRelative(-0.18f, 0.49f, -0.18f, 0.81f)
                verticalLineTo(13f)
                horizontalLineToRelative(-1.85f)
                verticalLineToRelative(-0.66f)
                horizontalLineToRelative(0.01f)
                close()
                moveTo(18f, 10.2f)
                curveTo(18f, 6.57f, 15.35f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-6f, 2.57f, -6f, 6.2f)
                curveToRelative(0f, 2.34f, 1.95f, 5.44f, 6f, 9.14f)
                curveToRelative(4.05f, -3.7f, 6f, -6.8f, 6f, -9.14f)
                close()
                moveTo(12f, 2f)
                curveToRelative(4.2f, 0f, 8f, 3.22f, 8f, 8.2f)
                curveToRelative(0f, 3.32f, -2.67f, 7.25f, -8f, 11.8f)
                curveToRelative(-5.33f, -4.55f, -8f, -8.48f, -8f, -11.8f)
                curveTo(4f, 5.22f, 7.8f, 2f, 12f, 2f)
                close()
            }
        }.build()
        return _NotListedLocation!!
    }

@Suppress("ObjectPropertyName")
private var _NotListedLocation: ImageVector? = null
