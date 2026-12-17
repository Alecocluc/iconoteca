package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Sunglasses: ImageVector
    get() {
        if (_Sunglasses != null) {
            return _Sunglasses!!
        }
        _Sunglasses = ImageVector.Builder(
            name = "Sunglasses",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(32f, 136f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(28f)
                arcToRelative(36f, 36f, 0f, false, true, -72f, 0f)
                close()
                moveToRelative(120f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                verticalLineTo(136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                arcTo(32f, 32f, 0f, false, false, 24f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 200f, 40f)
                close()
                moveToRelative(12.63f, 137.31f)
                lineTo(179.31f, 144f)
                horizontalLineTo(216f)
                verticalLineToRelative(20f)
                arcTo(27.8f, 27.8f, 0f, false, true, 212.63f, 177.31f)
                close()
                moveTo(40f, 164f)
                verticalLineTo(147.31f)
                lineToRelative(41.31f, 41.32f)
                arcTo(28f, 28f, 0f, false, true, 40f, 164f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(27.8f, 27.8f, 0f, false, true, -3.37f, 13.31f)
                lineTo(59.31f, 144f)
                horizontalLineTo(96f)
                close()
                moveToRelative(64f, 0f)
                verticalLineTo(147.31f)
                lineToRelative(41.31f, 41.32f)
                arcTo(28f, 28f, 0f, false, true, 160f, 164f)
                close()
            }
        }.build()
        return _Sunglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Sunglasses: ImageVector? = null
