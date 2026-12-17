package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Podcasts: ImageVector
    get() {
        if (_Podcasts != null) {
            return _Podcasts!!
        }
        _Podcasts = ImageVector.Builder(
            name = "Podcasts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                curveToRelative(0f, 0.74f, -0.4f, 1.38f, -1f, 1.72f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-7.28f)
                curveToRelative(-0.6f, -0.35f, -1f, -0.98f, -1f, -1.72f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-3.25f, -5.87f)
                curveToRelative(-2.27f, 0.46f, -4.12f, 2.28f, -4.61f, 4.55f)
                curveToRelative(-0.4f, 1.86f, 0.07f, 3.62f, 1.08f, 4.94f)
                curveToRelative(0.35f, 0.45f, 1.03f, 0.47f, 1.43f, 0.07f)
                lineToRelative(0.07f, -0.07f)
                curveToRelative(0.34f, -0.34f, 0.34f, -0.87f, 0.06f, -1.25f)
                curveToRelative(-0.68f, -0.9f, -0.98f, -2.1f, -0.66f, -3.37f)
                curveToRelative(0.35f, -1.42f, 1.52f, -2.57f, 2.95f, -2.88f)
                arcTo(3.99f, 3.99f, 0f, false, true, 16f, 12f)
                curveToRelative(0f, 0.87f, -0.28f, 1.67f, -0.76f, 2.32f)
                curveToRelative(-0.3f, 0.41f, -0.29f, 0.97f, 0.07f, 1.33f)
                curveToRelative(0.44f, 0.44f, 1.17f, 0.37f, 1.54f, -0.14f)
                curveToRelative(0.72f, -0.98f, 1.15f, -2.2f, 1.15f, -3.51f)
                curveToRelative(0f, -3.72f, -3.39f, -6.65f, -7.25f, -5.87f)
                close()
                moveToRelative(0.08f, -4.06f)
                curveToRelative(-4.53f, 0.51f, -8.22f, 4.18f, -8.76f, 8.71f)
                curveToRelative(-0.35f, 2.95f, 0.59f, 5.67f, 2.32f, 7.7f)
                curveToRelative(0.37f, 0.43f, 1.03f, 0.46f, 1.43f, 0.06f)
                lineToRelative(0.05f, -0.05f)
                curveToRelative(0.35f, -0.35f, 0.38f, -0.92f, 0.05f, -1.3f)
                arcToRelative(7.972f, 7.972f, 0f, false, true, -1.7f, -7.06f)
                curveToRelative(0.7f, -3.01f, 3.18f, -5.39f, 6.22f, -5.97f)
                curveTo(15.53f, 3.18f, 20f, 7.08f, 20f, 12f)
                curveToRelative(0f, 1.96f, -0.72f, 3.76f, -1.9f, 5.16f)
                arcToRelative(1f, 1f, 0f, false, false, 0.05f, 1.35f)
                curveToRelative(0.42f, 0.42f, 1.11f, 0.39f, 1.49f, -0.07f)
                arcTo(9.934f, 9.934f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.91f, -5.13f, -10.62f, -11.17f, -9.93f)
                close()
            }
        }.build()
        return _Podcasts!!
    }

@Suppress("ObjectPropertyName")
private var _Podcasts: ImageVector? = null
