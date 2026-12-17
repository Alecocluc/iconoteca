package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NoiseAware: ImageVector
    get() {
        if (_NoiseAware != null) {
            return _NoiseAware!!
        }
        _NoiseAware = ImageVector.Builder(
            name = "NoiseAware",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 15f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.003f, 1.003f, 0f, false, true, -1.95f, 0.32f)
                curveToRelative(-0.15f, -0.44f, -0.4f, -1.08f, -0.93f, -1.61f)
                lineToRelative(-1.36f, -1.36f)
                curveTo(9.28f, 11.87f, 9f, 11.19f, 9f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.95f, -0.5f)
                horizontalLineToRelative(2.02f)
                curveToRelative(-0.25f, -2.25f, -2.16f, -4f, -4.47f, -4f)
                curveTo(9.02f, 6f, 7f, 8.02f, 7f, 10.5f)
                curveToRelative(0f, 1.22f, 0.49f, 2.41f, 1.35f, 3.27f)
                lineToRelative(1.36f, 1.36f)
                curveToRelative(0.17f, 0.17f, 0.31f, 0.44f, 0.44f, 0.82f)
                arcTo(3.013f, 3.013f, 0f, false, false, 13f, 18f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.6f, 6.58f)
                lineToRelative(1.58f, 1.26f)
                curveToRelative(0.35f, -0.57f, 0.77f, -1.1f, 1.24f, -1.57f)
                lineTo(4.85f, 5.02f)
                curveToRelative(-0.47f, 0.47f, -0.88f, 1f, -1.25f, 1.56f)
                close()
                moveToRelative(5.86f, -2.16f)
                lineToRelative(-0.87f, -1.81f)
                curveToRelative(-0.63f, 0.23f, -1.24f, 0.52f, -1.8f, 0.87f)
                lineToRelative(0.87f, 1.81f)
                curveToRelative(0.56f, -0.36f, 1.16f, -0.65f, 1.8f, -0.87f)
                close()
                moveTo(4.49f, 9.26f)
                lineToRelative(-1.96f, -0.45f)
                curveToRelative(-0.21f, 0.63f, -0.36f, 1.28f, -0.44f, 1.95f)
                lineToRelative(1.96f, 0.45f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, 0.44f, -1.95f)
                close()
                moveTo(20.4f, 6.58f)
                arcToRelative(9.4f, 9.4f, 0f, false, false, -1.25f, -1.56f)
                lineToRelative(-1.58f, 1.26f)
                curveToRelative(0.48f, 0.47f, 0.89f, 0.99f, 1.24f, 1.57f)
                lineToRelative(1.59f, -1.27f)
                close()
                moveTo(4.04f, 12.79f)
                lineToRelative(-1.96f, 0.45f)
                curveToRelative(0.08f, 0.67f, 0.23f, 1.33f, 0.44f, 1.95f)
                lineToRelative(1.97f, -0.45f)
                curveToRelative(-0.22f, -0.62f, -0.38f, -1.27f, -0.45f, -1.95f)
                close()
                moveToRelative(13.17f, -9.31f)
                curveToRelative(-0.57f, -0.35f, -1.17f, -0.64f, -1.8f, -0.87f)
                lineToRelative(-0.87f, 1.81f)
                curveToRelative(0.64f, 0.22f, 1.24f, 0.51f, 1.8f, 0.87f)
                lineToRelative(0.87f, -1.81f)
                close()
                moveTo(13f, 4.07f)
                verticalLineTo(2.05f)
                curveToRelative(-0.33f, -0.03f, -0.66f, -0.05f, -1f, -0.05f)
                reflectiveCurveToRelative(-0.67f, 0.02f, -1f, 0.05f)
                verticalLineToRelative(2.02f)
                curveToRelative(0.33f, -0.04f, 0.66f, -0.07f, 1f, -0.07f)
                reflectiveCurveToRelative(0.67f, 0.03f, 1f, 0.07f)
                close()
                moveToRelative(-2f, 15.86f)
                verticalLineToRelative(2.02f)
                curveToRelative(0.33f, 0.03f, 0.66f, 0.05f, 1f, 0.05f)
                reflectiveCurveToRelative(0.67f, -0.02f, 1f, -0.05f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-0.33f, 0.04f, -0.66f, 0.07f, -1f, 0.07f)
                reflectiveCurveToRelative(-0.67f, -0.03f, -1f, -0.07f)
                close()
                moveToRelative(8.51f, -5.19f)
                lineToRelative(1.97f, 0.45f)
                curveToRelative(0.21f, -0.63f, 0.36f, -1.28f, 0.44f, -1.95f)
                lineToRelative(-1.96f, -0.45f)
                curveToRelative(-0.07f, 0.68f, -0.23f, 1.33f, -0.45f, 1.95f)
                close()
                moveToRelative(0.45f, -3.53f)
                lineToRelative(1.96f, -0.45f)
                arcToRelative(9.69f, 9.69f, 0f, false, false, -0.44f, -1.95f)
                lineToRelative(-1.97f, 0.45f)
                curveToRelative(0.22f, 0.62f, 0.38f, 1.27f, 0.45f, 1.95f)
                close()
                moveToRelative(-2.38f, 6.52f)
                lineToRelative(1.58f, 1.26f)
                curveToRelative(0.47f, -0.48f, 0.88f, -1f, 1.25f, -1.56f)
                lineToRelative(-1.58f, -1.26f)
                arcToRelative(9.4f, 9.4f, 0f, false, true, -1.25f, 1.56f)
                close()
                moveTo(6.79f, 20.52f)
                curveToRelative(0.57f, 0.35f, 1.17f, 0.64f, 1.8f, 0.87f)
                lineToRelative(0.87f, -1.81f)
                curveToRelative(-0.64f, -0.22f, -1.24f, -0.51f, -1.8f, -0.87f)
                lineToRelative(-0.87f, 1.81f)
                close()
                moveToRelative(7.75f, -0.94f)
                lineToRelative(0.87f, 1.81f)
                curveToRelative(0.63f, -0.23f, 1.24f, -0.52f, 1.8f, -0.87f)
                lineToRelative(-0.87f, -1.81f)
                curveToRelative(-0.56f, 0.36f, -1.16f, 0.65f, -1.8f, 0.87f)
                close()
                moveTo(3.6f, 17.42f)
                arcToRelative(9.4f, 9.4f, 0f, false, false, 1.25f, 1.56f)
                lineToRelative(1.58f, -1.26f)
                arcToRelative(7.87f, 7.87f, 0f, false, true, -1.24f, -1.57f)
                lineTo(3.6f, 17.42f)
                close()
            }
        }.build()
        return _NoiseAware!!
    }

@Suppress("ObjectPropertyName")
private var _NoiseAware: ImageVector? = null
