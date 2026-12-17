package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SlidersHorizontal: ImageVector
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
                moveTo(40f, 84f)
                horizontalLineTo(76.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(131.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(64f, -24f)
                arcTo(20f, 20f, 0f, true, true, 84f, 80f)
                arcTo(20f, 20f, 0f, false, true, 104f, 60f)
                close()
                moveTo(216f, 172f)
                horizontalLineTo(195.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(140.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-48f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 168f, 196f)
                close()
            }
        }.build()
        return _SlidersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SlidersHorizontal: ImageVector? = null
