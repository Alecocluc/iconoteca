package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Hearing: ImageVector
    get() {
        if (_Hearing != null) {
            return _Hearing!!
        }
        _Hearing = ImageVector.Builder(
            name = "Hearing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.64f, 2.64f)
                lineTo(6.22f, 1.22f)
                curveTo(4.23f, 3.21f, 3f, 5.96f, 3f, 9f)
                reflectiveCurveToRelative(1.23f, 5.79f, 3.22f, 7.78f)
                lineToRelative(1.41f, -1.41f)
                curveTo(6.01f, 13.74f, 5f, 11.49f, 5f, 9f)
                reflectiveCurveToRelative(1.01f, -4.74f, 2.64f, -6.36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 20f)
                curveToRelative(-0.29f, 0f, -0.56f, -0.06f, -0.76f, -0.15f)
                curveToRelative(-0.71f, -0.37f, -1.21f, -0.88f, -1.71f, -2.38f)
                curveToRelative(-0.51f, -1.56f, -1.47f, -2.29f, -2.39f, -3f)
                curveToRelative(-0.79f, -0.61f, -1.61f, -1.24f, -2.32f, -2.53f)
                curveTo(9.29f, 10.98f, 9f, 9.93f, 9f, 9f)
                curveToRelative(0f, -2.8f, 2.2f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.2f, 5f, 5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -3.93f, -3.07f, -7f, -7f, -7f)
                reflectiveCurveTo(7f, 5.07f, 7f, 9f)
                curveToRelative(0f, 1.26f, 0.38f, 2.65f, 1.07f, 3.9f)
                curveToRelative(0.91f, 1.65f, 1.98f, 2.48f, 2.85f, 3.15f)
                curveToRelative(0.81f, 0.62f, 1.39f, 1.07f, 1.71f, 2.05f)
                curveToRelative(0.6f, 1.82f, 1.37f, 2.84f, 2.73f, 3.55f)
                arcTo(3.999f, 3.999f, 0f, false, false, 21f, 18f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _Hearing!!
    }

@Suppress("ObjectPropertyName")
private var _Hearing: ImageVector? = null
