package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Paid: ImageVector
    get() {
        if (_Paid != null) {
            return _Paid!!
        }
        _Paid = ImageVector.Builder(
            name = "Paid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.41f, 0f, -8f, 3.59f, -8f, 8f)
                reflectiveCurveToRelative(3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
                moveToRelative(0.88f, 13.76f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(-1.29f)
                curveToRelative(-0.74f, -0.18f, -2.39f, -0.77f, -3.02f, -2.96f)
                lineToRelative(1.65f, -0.67f)
                curveToRelative(0.06f, 0.22f, 0.58f, 2.09f, 2.4f, 2.09f)
                curveToRelative(0.93f, 0f, 1.98f, -0.48f, 1.98f, -1.61f)
                curveToRelative(0f, -0.96f, -0.7f, -1.46f, -2.28f, -2.03f)
                curveToRelative(-1.1f, -0.39f, -3.35f, -1.03f, -3.35f, -3.31f)
                curveToRelative(0f, -0.1f, 0.01f, -2.4f, 2.62f, -2.96f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.24f)
                curveToRelative(1.84f, 0.32f, 2.51f, 1.79f, 2.66f, 2.23f)
                lineToRelative(-1.58f, 0.67f)
                curveToRelative(-0.11f, -0.35f, -0.59f, -1.34f, -1.9f, -1.34f)
                curveToRelative(-0.7f, 0f, -1.81f, 0.37f, -1.81f, 1.39f)
                curveToRelative(0f, 0.95f, 0.86f, 1.31f, 2.64f, 1.9f)
                curveToRelative(2.4f, 0.83f, 3.01f, 2.05f, 3.01f, 3.45f)
                curveToRelative(0f, 2.63f, -2.5f, 3.13f, -3.02f, 3.22f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.89f, 11.1f)
                curveToRelative(-1.78f, -0.59f, -2.64f, -0.96f, -2.64f, -1.9f)
                curveToRelative(0f, -1.02f, 1.11f, -1.39f, 1.81f, -1.39f)
                curveToRelative(1.31f, 0f, 1.79f, 0.99f, 1.9f, 1.34f)
                lineToRelative(1.58f, -0.67f)
                curveToRelative(-0.15f, -0.44f, -0.82f, -1.91f, -2.66f, -2.23f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(1.26f)
                curveToRelative(-2.6f, 0.56f, -2.62f, 2.85f, -2.62f, 2.96f)
                curveToRelative(0f, 2.27f, 2.25f, 2.91f, 3.35f, 3.31f)
                curveToRelative(1.58f, 0.56f, 2.28f, 1.07f, 2.28f, 2.03f)
                curveToRelative(0f, 1.13f, -1.05f, 1.61f, -1.98f, 1.61f)
                curveToRelative(-1.82f, 0f, -2.34f, -1.87f, -2.4f, -2.09f)
                lineToRelative(-1.66f, 0.67f)
                curveToRelative(0.63f, 2.19f, 2.28f, 2.78f, 3.02f, 2.96f)
                verticalLineTo(19f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(-1.24f)
                curveToRelative(0.52f, -0.09f, 3.02f, -0.59f, 3.02f, -3.22f)
                curveToRelative(0.01f, -1.39f, -0.6f, -2.61f, -3f, -3.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _Paid!!
    }

@Suppress("ObjectPropertyName")
private var _Paid: ImageVector? = null
