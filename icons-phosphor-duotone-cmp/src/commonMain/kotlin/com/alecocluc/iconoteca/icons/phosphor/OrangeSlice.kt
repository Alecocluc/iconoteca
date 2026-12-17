package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.OrangeSlice: ImageVector
    get() {
        if (_OrangeSlice != null) {
            return _OrangeSlice!!
        }
        _OrangeSlice = ImageVector.Builder(
            name = "OrangeSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 88f)
                arcTo(88f, 88f, 0f, false, true, 40f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 80f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(128f, 128f, 0f, false, false, 256f, 0f)
                arcTo(8f, 8f, 0f, false, false, 248f, 80f)
                close()
                moveTo(77.4f, 149.91f)
                lineToRelative(42.6f, -42.6f)
                verticalLineTo(167.6f)
                arcTo(79.59f, 79.59f, 0f, false, true, 77.4f, 149.91f)
                close()
                moveTo(66.09f, 138.6f)
                arcTo(79.59f, 79.59f, 0f, false, true, 48.4f, 96f)
                horizontalLineToRelative(60.29f)
                close()
                moveTo(136f, 107.31f)
                lineToRelative(42.6f, 42.6f)
                arcTo(79.59f, 79.59f, 0f, false, true, 136f, 167.6f)
                close()
                moveToRelative(53.91f, 31.29f)
                lineTo(147.31f, 96f)
                horizontalLineTo(207.6f)
                arcTo(79.59f, 79.59f, 0f, false, true, 189.91f, 138.6f)
                close()
                moveTo(128f, 200f)
                arcTo(112.15f, 112.15f, 0f, false, true, 16.28f, 96f)
                horizontalLineTo(32.34f)
                arcToRelative(96f, 96f, 0f, false, false, 191.32f, 0f)
                horizontalLineToRelative(16.06f)
                arcTo(112.15f, 112.15f, 0f, false, true, 128f, 200f)
                close()
            }
        }.build()
        return _OrangeSlice!!
    }

@Suppress("ObjectPropertyName")
private var _OrangeSlice: ImageVector? = null
