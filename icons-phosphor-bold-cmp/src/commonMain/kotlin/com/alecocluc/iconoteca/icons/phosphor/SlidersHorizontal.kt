package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SlidersHorizontal: ImageVector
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
                moveTo(40f, 92f)
                horizontalLineTo(70.06f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(137.94f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(64f, -24f)
                arcTo(12f, 12f, 0f, true, true, 92f, 80f)
                arcTo(12f, 12f, 0f, false, true, 104f, 68f)
                close()
                moveToRelative(112f, 96f)
                horizontalLineTo(201.94f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(94.06f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-48f, 24f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 188f)
                close()
            }
        }.build()
        return _SlidersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SlidersHorizontal: ImageVector? = null
