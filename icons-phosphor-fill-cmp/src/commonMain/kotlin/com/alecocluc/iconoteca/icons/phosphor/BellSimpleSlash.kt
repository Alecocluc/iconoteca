package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BellSimpleSlash: ImageVector
    get() {
        if (_BellSimpleSlash != null) {
            return _BellSimpleSlash!!
        }
        _BellSimpleSlash = ImageVector.Builder(
            name = "BellSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.94f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineTo(182.66f, 200f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -13.8f, -24.06f)
                curveTo(39.75f, 166.38f, 48f, 139.34f, 48f, 104f)
                arcTo(79.49f, 79.49f, 0f, false, true, 58.84f, 63.8f)
                lineTo(42.1f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.94f, 34.62f)
                close()
                moveTo(160f, 216f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(58.51f, -47.12f)
                curveTo(216.07f, 162.59f, 208f, 139.35f, 208f, 104f)
                arcTo(80f, 80f, 0f, false, false, 88.54f, 34.4f)
                arcToRelative(8f, 8f, 0f, false, false, -2f, 12.34f)
                lineTo(205.17f, 177.18f)
                arcToRelative(8f, 8f, 0f, false, false, 13.36f, -8.3f)
                close()
            }
        }.build()
        return _BellSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleSlash: ImageVector? = null
