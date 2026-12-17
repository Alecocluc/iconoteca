package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.65f, 29.53f)
                arcToRelative(20f, 20f, 0f, false, false, -21.79f, 4.34f)
                curveToRelative(-0.2f, 0.2f, -0.39f, 0.4f, -0.57f, 0.61f)
                lineToRelative(-15f, 17.3f)
                arcToRelative(115.34f, 115.34f, 0f, false, false, -116.5f, 0f)
                lineToRelative(-15f, -17.3f)
                curveToRelative(-0.18f, -0.21f, -0.37f, -0.41f, -0.57f, -0.61f)
                arcTo(20f, 20f, 0f, false, false, 20f, 48f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 55.14f, 48.45f, 100f, 108f, 100f)
                reflectiveCurveToRelative(108f, -44.86f, 108f, -100f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 223.65f, 29.53f)
                close()
                moveTo(212f, 136f)
                curveToRelative(0f, 38.22f, -31.35f, 69.93f, -72f, 75.21f)
                verticalLineTo(197f)
                lineToRelative(12.49f, -12.49f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(128f, 175f)
                lineToRelative(-7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(116f, 197f)
                verticalLineToRelative(14.24f)
                curveToRelative(-40.65f, -5.28f, -72f, -37f, -72f, -75.21f)
                verticalLineTo(58.74f)
                lineTo(58.54f, 75.47f)
                arcToRelative(12f, 12f, 0f, false, false, 16.21f, 1.76f)
                arcTo(86f, 86f, 0f, false, true, 96f, 65.74f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(60.35f)
                quadToRelative(4f, -0.35f, 8f, -0.35f)
                reflectiveQuadToRelative(8f, 0.35f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(65.74f)
                arcToRelative(86.2f, 86.2f, 0f, false, true, 21.25f, 11.49f)
                arcToRelative(12f, 12f, 0f, false, false, 16.21f, -1.76f)
                lineTo(212f, 58.74f)
                close()
                moveToRelative(-112f, 4f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 188f, 140f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
