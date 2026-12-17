package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SlidersHorizontal: ImageVector
    get() {
        if (_SlidersHorizontal != null) {
            return _SlidersHorizontal!!
        }
        _SlidersHorizontal = ImageVector.Builder(
            name = "SlidersHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 86f)
                horizontalLineTo(74.6f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(133.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(64f, -24f)
                arcTo(18f, 18f, 0f, true, true, 86f, 80f)
                arcTo(18f, 18f, 0f, false, true, 104f, 62f)
                close()
                moveTo(216f, 170f)
                horizontalLineTo(197.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(98.6f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-48f, 24f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 168f, 194f)
                close()
            }
        }.build()
        return _SlidersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SlidersHorizontal: ImageVector? = null
