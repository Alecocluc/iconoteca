package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BaseballCap: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, false, 26f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(22f, 22f, 0f, false, false, 35f, 17.74f)
                curveToRelative(12.38f, -9f, 34.06f, -19.74f, 67f, -19.74f)
                reflectiveCurveToRelative(54.61f, 10.73f, 67f, 19.73f)
                arcTo(22f, 22f, 0f, false, false, 230f, 184f)
                verticalLineTo(128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(90f, 102f)
                verticalLineToRelative(12.5f)
                arcToRelative(164.29f, 164.29f, 0f, false, false, -44.8f, -20.3f)
                arcTo(165.07f, 165.07f, 0f, false, false, 141.69f, 39f)
                arcTo(90.15f, 90.15f, 0f, false, true, 218f, 128f)
                close()
                moveToRelative(-57.21f, -10.78f)
                arcToRelative(168.56f, 168.56f, 0f, false, false, -65.58f, 0f)
                curveToRelative(5f, -38.38f, 24.16f, -65.59f, 32.79f, -76.14f)
                curveTo(136.63f, 51.65f, 155.8f, 78.85f, 160.79f, 117.23f)
                close()
                moveTo(114.31f, 39f)
                arcTo(165.07f, 165.07f, 0f, false, false, 82.8f, 120.21f)
                arcTo(164.29f, 164.29f, 0f, false, false, 38f, 140.51f)
                verticalLineTo(128f)
                arcTo(90.15f, 90.15f, 0f, false, true, 114.31f, 39f)
                close()
                moveToRelative(98.26f, 153.85f)
                arcTo(9.94f, 9.94f, 0f, false, true, 202f, 192f)
                curveToRelative(-13.82f, -10f, -37.88f, -22f, -74f, -22f)
                reflectiveCurveToRelative(-60.22f, 12f, -74f, 22f)
                arcToRelative(9.92f, 9.92f, 0f, false, true, -10.53f, 0.85f)
                arcTo(9.79f, 9.79f, 0f, false, true, 38f, 184f)
                verticalLineTo(155f)
                arcToRelative(154f, 154f, 0f, false, true, 180f, 0f)
                verticalLineToRelative(29f)
                arcTo(9.79f, 9.79f, 0f, false, true, 212.57f, 192.89f)
                close()
            }
        }.build()
        return _BaseballCap!!
    }

@Suppress("ObjectPropertyName")
private var _BaseballCap: ImageVector? = null
