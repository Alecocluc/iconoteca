package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Landslide: ImageVector
    get() {
        if (_Landslide != null) {
            return _Landslide!!
        }
        _Landslide = ImageVector.Builder(
            name = "Landslide",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.47f, 13.79f)
                lineToRelative(-2.58f, -1.03f)
                lineTo(6f, 15.05f)
                lineToRelative(-4f, -1.54f)
                verticalLineToRelative(2.1f)
                lineToRelative(4f, 1.34f)
                close()
                moveToRelative(-4.9f, -2.37f)
                lineTo(8.6f, 8.8f)
                curveTo(8.22f, 8.3f, 7.63f, 8f, 7f, 8f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1.61f)
                lineToRelative(4f, 1.33f)
                lineToRelative(4.57f, -1.52f)
                close()
                moveTo(6f, 19.05f)
                lineToRelative(-4f, -1.33f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.65f, 0f, 2.59f, -1.88f, 1.6f, -3.2f)
                lineToRelative(-2.57f, -3.42f)
                lineTo(6f, 19.05f)
                close()
                moveToRelative(11f, -14.4f)
                verticalLineTo(2.64f)
                arcTo(2f, 2f, 0f, false, false, 15.39f, 0.68f)
                lineTo(12.81f, 0.16f)
                curveToRelative(-0.52f, -0.1f, -1.06f, 0f, -1.5f, 0.3f)
                lineToRelative(-1.42f, 0.95f)
                curveTo(9.33f, 1.78f, 9f, 2.4f, 9f, 3.07f)
                verticalLineToRelative(1.86f)
                curveToRelative(0f, 0.67f, 0.33f, 1.29f, 0.89f, 1.66f)
                lineToRelative(1.23f, 0.82f)
                curveToRelative(0.55f, 0.37f, 1.24f, 0.44f, 1.85f, 0.19f)
                lineToRelative(2.77f, -1.11f)
                curveTo(16.5f, 6.2f, 17f, 5.46f, 17f, 4.65f)
                close()
                moveToRelative(0.75f, 2.95f)
                lineToRelative(-1f, 0.8f)
                curveToRelative(-0.47f, 0.38f, -0.75f, 0.95f, -0.75f, 1.56f)
                verticalLineToRelative(1.08f)
                curveToRelative(0f, 0.61f, 0.28f, 1.18f, 0.75f, 1.56f)
                lineToRelative(0.8f, 0.64f)
                curveToRelative(0.58f, 0.47f, 1.38f, 0.57f, 2.06f, 0.27f)
                lineToRelative(2.2f, -0.98f)
                curveToRelative(0.72f, -0.32f, 1.19f, -1.04f, 1.19f, -1.83f)
                verticalLineTo(9.6f)
                curveToRelative(0f, -0.94f, -0.65f, -1.75f, -1.57f, -1.95f)
                lineToRelative(-2f, -0.44f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -1.68f, 0.39f)
                close()
            }
        }.build()
        return _Landslide!!
    }

@Suppress("ObjectPropertyName")
private var _Landslide: ImageVector? = null
