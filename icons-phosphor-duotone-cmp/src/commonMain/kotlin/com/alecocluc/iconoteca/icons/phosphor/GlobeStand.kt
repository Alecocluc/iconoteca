package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GlobeStand: ImageVector
    get() {
        if (_GlobeStand != null) {
            return _GlobeStand!!
        }
        _GlobeStand = ImageVector.Builder(
            name = "GlobeStand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 96f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72f, 72f, 0f, false, true, 200f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 176f)
                arcTo(80f, 80f, 0f, true, false, 48f, 96f)
                arcTo(80.09f, 80.09f, 0f, false, false, 128f, 176f)
                close()
                moveToRelative(0f, -144f)
                arcTo(64f, 64f, 0f, true, true, 64f, 96f)
                arcTo(64.07f, 64.07f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(77.77f, 133.5f)
                arcToRelative(8f, 8f, 0f, false, true, -0.23f, 11.32f)
                arcTo(111.21f, 111.21f, 0f, false, true, 136f, 207.72f)
                verticalLineTo(224f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(207.71f)
                arcTo(112f, 112f, 0f, false, true, 47.18f, 18.46f)
                arcTo(8f, 8f, 0f, true, true, 58.72f, 29.54f)
                arcTo(96f, 96f, 0f, false, false, 194.46f, 165.28f)
                arcTo(8f, 8f, 0f, false, true, 205.77f, 165.5f)
                close()
            }
        }.build()
        return _GlobeStand!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand: ImageVector? = null
