package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Webhook: ImageVector
    get() {
        if (_Webhook != null) {
            return _Webhook!!
        }
        _Webhook = ImageVector.Builder(
            name = "Webhook",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 15f)
                horizontalLineToRelative(5.88f)
                curveToRelative(0.27f, -0.31f, 0.67f, -0.5f, 1.12f, -0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                curveToRelative(-0.44f, 0f, -0.84f, -0.19f, -1.12f, -0.5f)
                horizontalLineTo(11.9f)
                arcTo(5f, 5f, 0f, true, true, 6f, 11.1f)
                verticalLineToRelative(2.07f)
                curveToRelative(-1.16f, 0.41f, -2f, 1.53f, -2f, 2.83f)
                curveToRelative(0f, 1.65f, 1.35f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.35f, 3f, -3f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(2.5f, -11f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, -3.45f, 8.62f)
                lineToRelative(-2.35f, 3.9f)
                curveToRelative(-0.68f, 0.14f, -1.2f, 0.75f, -1.2f, 1.48f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                arcToRelative(1.498f, 1.498f, 0f, false, false, 1.43f, -1.95f)
                lineToRelative(3.38f, -5.63f)
                arcTo(3.003f, 3.003f, 0f, false, true, 9.5f, 7f)
                curveToRelative(0f, -1.65f, 1.35f, -3f, 3f, -3f)
                close()
                moveToRelative(4.5f, 9f)
                curveToRelative(-0.64f, 0f, -1.23f, 0.2f, -1.72f, 0.54f)
                lineToRelative(-3.05f, -5.07f)
                curveTo(11.53f, 8.35f, 11f, 7.74f, 11f, 7f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveTo(14f, 6.17f, 14f, 7f)
                curveToRelative(0f, 0.15f, -0.02f, 0.29f, -0.06f, 0.43f)
                lineToRelative(2.19f, 3.65f)
                curveToRelative(0.28f, -0.05f, 0.57f, -0.08f, 0.87f, -0.08f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, -4.33f, -2.5f)
                horizontalLineToRelative(2.67f)
                curveToRelative(0.48f, 0.32f, 1.05f, 0.5f, 1.66f, 0.5f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveToRelative(-1.35f, -3f, -3f, -3f)
                close()
            }
        }.build()
        return _Webhook!!
    }

@Suppress("ObjectPropertyName")
private var _Webhook: ImageVector? = null
