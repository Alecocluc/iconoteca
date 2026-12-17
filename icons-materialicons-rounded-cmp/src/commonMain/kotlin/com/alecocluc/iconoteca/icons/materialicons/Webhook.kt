package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Webhook: ImageVector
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
                moveTo(2f, 16f)
                curveToRelative(0f, -1.84f, 1f, -3.45f, 2.48f, -4.32f)
                curveToRelative(0.67f, -0.39f, 1.52f, 0.08f, 1.52f, 0.86f)
                curveToRelative(0f, 0.36f, -0.19f, 0.68f, -0.5f, 0.86f)
                curveToRelative(-0.9f, 0.52f, -1.5f, 1.49f, -1.5f, 2.6f)
                curveToRelative(0f, 1.85f, 1.68f, 3.31f, 3.6f, 2.94f)
                curveToRelative(1.42f, -0.28f, 2.4f, -1.61f, 2.4f, -3.06f)
                curveToRelative(0f, -0.49f, 0.39f, -0.88f, 0.88f, -0.88f)
                horizontalLineToRelative(5f)
                curveToRelative(0.27f, -0.31f, 0.67f, -0.5f, 1.12f, -0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                curveToRelative(-0.44f, 0f, -0.84f, -0.19f, -1.12f, -0.5f)
                horizontalLineTo(11.9f)
                arcTo(5f, 5f, 0f, false, true, 2f, 16f)
                close()
                moveToRelative(14.37f, -9f)
                curveToRelative(0.65f, 0f, 1.14f, -0.62f, 0.97f, -1.25f)
                arcTo(4.99f, 4.99f, 0f, false, false, 12.5f, 2f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, -3.45f, 8.62f)
                lineToRelative(-2.35f, 3.9f)
                curveToRelative(-0.68f, 0.14f, -1.2f, 0.75f, -1.2f, 1.48f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                arcToRelative(1.498f, 1.498f, 0f, false, false, 1.43f, -1.95f)
                lineToRelative(2.86f, -4.75f)
                curveToRelative(0.25f, -0.41f, 0.13f, -0.95f, -0.28f, -1.19f)
                curveToRelative(-0.9f, -0.53f, -1.51f, -1.5f, -1.51f, -2.61f)
                curveToRelative(0f, -1.65f, 1.35f, -3f, 3f, -3f)
                curveToRelative(1.38f, 0f, 2.54f, 0.93f, 2.89f, 2.2f)
                curveToRelative(0.13f, 0.46f, 0.51f, 0.8f, 0.98f, 0.8f)
                close()
                moveToRelative(0.63f, 6f)
                curveToRelative(-0.38f, 0f, -0.75f, 0.07f, -1.09f, 0.2f)
                curveToRelative(-0.4f, 0.16f, -0.86f, -0.04f, -1.08f, -0.41f)
                lineToRelative(-2.6f, -4.32f)
                curveTo(11.53f, 8.35f, 11f, 7.74f, 11f, 7f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveTo(14f, 6.17f, 14f, 7f)
                curveToRelative(0f, 0.15f, -0.02f, 0.29f, -0.06f, 0.43f)
                lineToRelative(2.19f, 3.65f)
                curveToRelative(0.28f, -0.05f, 0.57f, -0.08f, 0.87f, -0.08f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                curveToRelative(-0.86f, 0f, -1.68f, -0.22f, -2.39f, -0.61f)
                curveToRelative(-0.92f, -0.5f, -0.58f, -1.89f, 0.47f, -1.89f)
                curveToRelative(0.17f, 0f, 0.34f, 0.05f, 0.49f, 0.14f)
                curveToRelative(0.42f, 0.23f, 0.91f, 0.36f, 1.43f, 0.36f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveToRelative(-1.35f, -3f, -3f, -3f)
                close()
            }
        }.build()
        return _Webhook!!
    }

@Suppress("ObjectPropertyName")
private var _Webhook: ImageVector? = null
