package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Tsunami: ImageVector
    get() {
        if (_Tsunami != null) {
            return _Tsunami!!
        }
        _Tsunami = ImageVector.Builder(
            name = "Tsunami",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4.04f, 14f)
                curveToRelative(0.47f, -0.24f, 0.68f, -0.41f, 1.3f, -0.87f)
                curveToRelative(2f, 1.48f, 3.07f, 1.39f, 3.79f, 1.32f)
                arcTo(7.471f, 7.471f, 0f, false, true, 8f, 10.5f)
                curveToRelative(0f, -1.67f, 0.54f, -3.21f, 1.47f, -4.46f)
                curveTo(6.41f, 7.52f, 4.3f, 10.46f, 4.04f, 14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 17.63f)
                curveToRelative(-0.66f, 0.49f, -2.92f, 2.76f, -6.67f, 0f)
                curveTo(3.43f, 19.03f, 2.65f, 19f, 2f, 19f)
                verticalLineToRelative(2f)
                curveToRelative(1.16f, 0f, 2.3f, -0.32f, 3.33f, -0.93f)
                arcToRelative(6.535f, 6.535f, 0f, false, false, 6.67f, 0f)
                arcToRelative(6.535f, 6.535f, 0f, false, false, 6.67f, 0f)
                curveToRelative(1.03f, 0.61f, 2.17f, 0.93f, 3.33f, 0.93f)
                verticalLineToRelative(-2f)
                curveToRelative(-0.66f, 0f, -1.5f, -0.02f, -3.33f, -1.37f)
                curveToRelative(-3.8f, 2.8f, -6.13f, 0.4f, -6.67f, 0f)
                close()
                moveTo(19.33f, 12f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.67f)
                curveTo(17.5f, 10f, 16f, 8.5f, 16f, 6.67f)
                curveToRelative(0f, -1.02f, 0.38f, -1.74f, 1.09f, -3.34f)
                curveToRelative(-1.37f, -0.21f, -2f, -0.33f, -3.09f, -0.33f)
                curveTo(7.36f, 3f, 2.15f, 8.03f, 2.01f, 14.5f)
                lineToRelative(-0.01f, 2f)
                curveToRelative(1.16f, 0f, 2.3f, -0.32f, 3.33f, -0.93f)
                arcToRelative(6.535f, 6.535f, 0f, false, false, 6.67f, 0f)
                arcToRelative(6.535f, 6.535f, 0f, false, false, 6.67f, 0f)
                curveToRelative(1.03f, 0.61f, 2.17f, 0.93f, 3.33f, 0.93f)
                verticalLineToRelative(-2f)
                curveToRelative(-0.66f, 0f, -1.5f, -0.02f, -3.33f, -1.37f)
                curveToRelative(-3.8f, 2.8f, -6.12f, 0.4f, -6.67f, 0f)
                curveToRelative(-0.9f, 0.67f, -0.54f, 0.41f, -0.91f, 0.63f)
                curveToRelative(-0.7f, -0.94f, -1.09f, -2.06f, -1.09f, -3.26f)
                curveToRelative(0f, -2.58f, 1.77f, -4.74f, 4.21f, -5.33f)
                curveToRelative(-0.13f, 0.51f, -0.21f, 1.02f, -0.21f, 1.5f)
                curveTo(14f, 9.61f, 16.39f, 12f, 19.33f, 12f)
                close()
                moveToRelative(-10.2f, 2.45f)
                curveToRelative(-0.72f, 0.07f, -1.79f, 0.16f, -3.79f, -1.32f)
                curveToRelative(-0.62f, 0.46f, -0.82f, 0.63f, -1.3f, 0.87f)
                curveToRelative(0.27f, -3.53f, 2.38f, -6.48f, 5.43f, -7.96f)
                arcTo(7.432f, 7.432f, 0f, false, false, 8f, 10.5f)
                curveToRelative(0f, 1.42f, 0.4f, 2.77f, 1.13f, 3.95f)
                close()
            }
        }.build()
        return _Tsunami!!
    }

@Suppress("ObjectPropertyName")
private var _Tsunami: ImageVector? = null
