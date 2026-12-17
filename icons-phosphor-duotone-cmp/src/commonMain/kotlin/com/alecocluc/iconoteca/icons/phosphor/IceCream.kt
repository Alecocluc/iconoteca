package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.IceCream: ImageVector
    get() {
        if (_IceCream != null) {
            return _IceCream!!
        }
        _IceCream = ImageVector.Builder(
            name = "IceCream",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 112f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -32f)
                verticalLineTo(88f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                verticalLineToRelative(8f)
                arcTo(16f, 16f, 0f, false, true, 216f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 89.37f)
                verticalLineTo(88f)
                arcTo(80f, 80f, 0f, false, false, 48f, 88f)
                verticalLineToRelative(1.37f)
                arcTo(24f, 24f, 0f, false, false, 56f, 136f)
                horizontalLineToRelative(3.36f)
                lineToRelative(61.69f, 108f)
                arcToRelative(8f, 8f, 0f, false, false, 13.9f, 0f)
                lineToRelative(61.69f, -108f)
                horizontalLineTo(200f)
                arcToRelative(24f, 24f, 0f, false, false, 8f, -46.63f)
                close()
                moveTo(128f, 223.88f)
                lineTo(77.79f, 136f)
                horizontalLineTo(97.07f)
                lineToRelative(40.57f, 71f)
                close()
                moveTo(134.79f, 136f)
                lineToRelative(21.71f, 38f)
                lineToRelative(-9.64f, 16.88f)
                lineTo(115.5f, 136f)
                close()
                moveToRelative(30.92f, 21.88f)
                lineTo(153.21f, 136f)
                horizontalLineToRelative(25f)
                close()
                moveTo(200f, 120f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcToRelative(64f, 64f, 0f, false, true, 128f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _IceCream!!
    }

@Suppress("ObjectPropertyName")
private var _IceCream: ImageVector? = null
