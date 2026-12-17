package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Alien: ImageVector
    get() {
        if (_Alien != null) {
            return _Alien!!
        }
        _Alien = ImageVector.Builder(
            name = "Alien",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 18f)
                arcToRelative(94.11f, 94.11f, 0f, false, false, -94f, 94f)
                curveToRelative(0f, 23.6f, 12.41f, 54.2f, 33.21f, 81.83f)
                curveTo(83.27f, 215.18f, 107.68f, 238f, 128f, 238f)
                reflectiveCurveToRelative(44.73f, -22.82f, 60.79f, -44.17f)
                curveTo(209.59f, 166.2f, 222f, 135.6f, 222f, 112f)
                arcTo(94.11f, 94.11f, 0f, false, false, 128f, 18f)
                close()
                moveToRelative(51.21f, 168.62f)
                curveTo(161.48f, 210.17f, 140.91f, 226f, 128f, 226f)
                reflectiveCurveToRelative(-33.48f, -15.83f, -51.21f, -39.38f)
                curveTo(57.8f, 161.37f, 46f, 132.78f, 46f, 112f)
                arcToRelative(82f, 82f, 0f, false, true, 164f, 0f)
                curveTo(210f, 132.78f, 198.2f, 161.37f, 179.21f, 186.62f)
                close()
                moveTo(118f, 136f)
                arcTo(38f, 38f, 0f, false, false, 80f, 98f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                arcTo(14f, 14f, 0f, false, false, 118f, 136f)
                close()
                moveToRelative(-14f, 2f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, -26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                arcTo(2f, 2f, 0f, false, true, 104f, 138f)
                close()
                moveToRelative(72f, -40f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, 38f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                arcTo(14f, 14f, 0f, false, false, 176f, 98f)
                close()
                moveToRelative(-24f, 40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, -26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcTo(26f, 26f, 0f, false, true, 152f, 138f)
                close()
                moveToRelative(-2f, 46f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 184f)
                close()
            }
        }.build()
        return _Alien!!
    }

@Suppress("ObjectPropertyName")
private var _Alien: ImageVector? = null
