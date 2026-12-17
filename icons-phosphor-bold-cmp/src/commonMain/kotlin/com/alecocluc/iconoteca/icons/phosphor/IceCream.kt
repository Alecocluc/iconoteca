package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.IceCream: ImageVector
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
            ) {
                moveTo(212f, 86.7f)
                arcToRelative(84f, 84f, 0f, false, false, -168f, 0f)
                arcTo(28f, 28f, 0f, false, false, 56f, 140f)
                horizontalLineToRelative(1f)
                lineToRelative(60.54f, 106f)
                arcToRelative(12f, 12f, 0f, false, false, 20.84f, 0f)
                lineTo(199f, 140f)
                horizontalLineToRelative(1f)
                arcToRelative(28f, 28f, 0f, false, false, 12f, -53.3f)
                close()
                moveTo(128f, 215.81f)
                lineTo(84.68f, 140f)
                horizontalLineToRelative(26.07f)
                lineTo(141f, 193f)
                close()
                moveToRelative(26.86f, -47f)
                lineTo(138.39f, 140f)
                horizontalLineToRelative(32.93f)
                close()
                moveTo(200f, 116f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcTo(12f, 12f, 0f, false, false, 68f, 96f)
                verticalLineTo(88f)
                arcToRelative(60f, 60f, 0f, false, true, 120f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _IceCream!!
    }

@Suppress("ObjectPropertyName")
private var _IceCream: ImageVector? = null
