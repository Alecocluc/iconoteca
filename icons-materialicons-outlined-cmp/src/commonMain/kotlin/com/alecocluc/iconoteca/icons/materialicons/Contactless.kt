package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Contactless: ImageVector
    get() {
        if (_Contactless != null) {
            return _Contactless!!
        }
        _Contactless = ImageVector.Builder(
            name = "Contactless",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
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
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.1f, 10.18f)
                arcToRelative(4.384f, 4.384f, 0f, false, true, 0f, 3.66f)
                lineToRelative(1.37f, 0.62f)
                curveToRelative(0.37f, -0.81f, 0.55f, -1.65f, 0.54f, -2.5f)
                curveToRelative(-0.01f, -0.84f, -0.19f, -1.65f, -0.54f, -2.4f)
                lineToRelative(-1.37f, 0.62f)
                close()
                moveToRelative(6.23f, -2.85f)
                curveToRelative(0.78f, 1.57f, 1.18f, 3.14f, 1.18f, 4.64f)
                curveToRelative(0f, 1.51f, -0.4f, 3.09f, -1.18f, 4.69f)
                lineToRelative(1.35f, 0.66f)
                curveToRelative(0.88f, -1.81f, 1.33f, -3.61f, 1.33f, -5.35f)
                curveToRelative(0f, -1.74f, -0.45f, -3.53f, -1.33f, -5.31f)
                lineToRelative(-1.35f, 0.67f)
                close()
                moveTo(10.2f, 8.72f)
                curveToRelative(0.53f, 1.07f, 0.8f, 2.21f, 0.8f, 3.4f)
                curveToRelative(0f, 1.17f, -0.26f, 2.23f, -0.78f, 3.15f)
                lineToRelative(1.3f, 0.74f)
                curveToRelative(0.65f, -1.15f, 0.98f, -2.45f, 0.98f, -3.89f)
                curveToRelative(0f, -1.42f, -0.32f, -2.79f, -0.96f, -4.07f)
                lineToRelative(-1.34f, 0.67f)
                close()
            }
        }.build()
        return _Contactless!!
    }

@Suppress("ObjectPropertyName")
private var _Contactless: ImageVector? = null
