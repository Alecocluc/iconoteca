package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MagnifyingGlassPlus: ImageVector
    get() {
        if (_MagnifyingGlassPlus != null) {
            return _MagnifyingGlassPlus!!
        }
        _MagnifyingGlassPlus = ImageVector.Builder(
            name = "MagnifyingGlassPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 112f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(124f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(124f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(20f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 156f, 112f)
                close()
                moveToRelative(76.49f, 120.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(168f, 185f)
                arcToRelative(92.12f, 92.12f, 0f, true, true, 17f, -17f)
                lineToRelative(47.54f, 47.53f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 232.49f)
                close()
                moveTo(112f, 180f)
                arcToRelative(68f, 68f, 0f, true, false, -68f, -68f)
                arcTo(68.08f, 68.08f, 0f, false, false, 112f, 180f)
                close()
            }
        }.build()
        return _MagnifyingGlassPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassPlus: ImageVector? = null
