package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MapPin: ImageVector
    get() {
        if (_MapPin != null) {
            return _MapPin!!
        }
        _MapPin = ImageVector.Builder(
            name = "MapPin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 60f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 60f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 124f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                curveToRelative(0f, 77.36f, 81.64f, 135.4f, 85.12f, 137.83f)
                arcToRelative(12f, 12f, 0f, false, false, 13.76f, 0f)
                arcToRelative(259f, 259f, 0f, false, false, 42.18f, -39f)
                curveTo(205.15f, 170.57f, 220f, 136.37f, 220f, 104f)
                arcTo(92.1f, 92.1f, 0f, false, false, 128f, 12f)
                close()
                moveToRelative(31.3f, 174.71f)
                arcTo(249.35f, 249.35f, 0f, false, true, 128f, 216.89f)
                arcToRelative(249.35f, 249.35f, 0f, false, true, -31.3f, -30.18f)
                curveTo(80f, 167.37f, 60f, 137.31f, 60f, 104f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                curveTo(196f, 137.31f, 176f, 167.37f, 159.3f, 186.71f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
