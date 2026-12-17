package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BaseballCap: ImageVector
    get() {
        if (_BaseballCap != null) {
            return _BaseballCap!!
        }
        _BaseballCap = ImageVector.Builder(
            name = "BaseballCap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100.12f, 100.12f, 0f, false, false, 28f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, false, 31.84f, 16.12f)
                curveTo(72.46f, 191f, 94.53f, 180f, 128f, 180f)
                reflectiveCurveToRelative(55.54f, 10.94f, 68.16f, 20.12f)
                arcToRelative(20f, 20f, 0f, false, false, 21f, 1.67f)
                arcTo(19.87f, 19.87f, 0f, false, false, 228f, 184f)
                verticalLineTo(128f)
                arcTo(100.12f, 100.12f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(92f, 100f)
                verticalLineToRelative(16.23f)
                arcToRelative(162.31f, 162.31f, 0f, false, false, -48.67f, -22.47f)
                arcToRelative(162.56f, 162.56f, 0f, false, false, -34.15f, -85.31f)
                arcTo(92.12f, 92.12f, 0f, false, true, 220f, 128f)
                close()
                moveToRelative(-56.9f, -8.26f)
                arcToRelative(166.58f, 166.58f, 0f, false, false, -70.2f, 0f)
                curveTo(97.64f, 76.93f, 120f, 47.31f, 128f, 38f)
                curveTo(136f, 47.32f, 158.36f, 76.93f, 163.1f, 119.75f)
                close()
                moveTo(118.82f, 36.46f)
                arcToRelative(162.56f, 162.56f, 0f, false, false, -34.15f, 85.31f)
                arcTo(162.31f, 162.31f, 0f, false, false, 36f, 144.24f)
                verticalLineTo(128f)
                arcTo(92.12f, 92.12f, 0f, false, true, 118.82f, 36.46f)
                close()
                moveToRelative(94.66f, 158.21f)
                arcToRelative(11.88f, 11.88f, 0f, false, true, -12.61f, -1f)
                curveTo(187.29f, 183.78f, 163.62f, 172f, 128f, 172f)
                reflectiveCurveToRelative(-59.29f, 11.77f, -72.87f, 21.65f)
                arcToRelative(11.88f, 11.88f, 0f, false, true, -12.61f, 1f)
                arcTo(11.75f, 11.75f, 0f, false, true, 36f, 184f)
                verticalLineTo(154f)
                arcToRelative(156f, 156f, 0f, false, true, 184f, 0f)
                verticalLineToRelative(30f)
                arcTo(11.75f, 11.75f, 0f, false, true, 213.48f, 194.67f)
                close()
            }
        }.build()
        return _BaseballCap!!
    }

@Suppress("ObjectPropertyName")
private var _BaseballCap: ImageVector? = null
