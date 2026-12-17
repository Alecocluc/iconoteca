package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GlobeStand: ImageVector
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
            ) {
                moveTo(128f, 174f)
                arcTo(78f, 78f, 0f, true, false, 50f, 96f)
                arcTo(78.09f, 78.09f, 0f, false, false, 128f, 174f)
                close()
                moveToRelative(0f, -144f)
                arcTo(66f, 66f, 0f, true, true, 62f, 96f)
                arcTo(66.08f, 66.08f, 0f, false, true, 128f, 30f)
                close()
                moveToRelative(76.33f, 136.89f)
                arcToRelative(6f, 6f, 0f, false, true, -0.17f, 8.48f)
                arcTo(109.21f, 109.21f, 0f, false, true, 134f, 205.83f)
                verticalLineTo(226f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(26f)
                verticalLineTo(205.83f)
                arcTo(110f, 110f, 0f, false, true, 18f, 97.06f)
                arcTo(109.36f, 109.36f, 0f, false, true, 48.62f, 19.84f)
                arcToRelative(6f, 6f, 0f, false, true, 8.66f, 8.32f)
                arcTo(98f, 98f, 0f, false, false, 195.84f, 166.72f)
                arcTo(6f, 6f, 0f, false, true, 204.33f, 166.89f)
                close()
            }
        }.build()
        return _GlobeStand!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand: ImageVector? = null
