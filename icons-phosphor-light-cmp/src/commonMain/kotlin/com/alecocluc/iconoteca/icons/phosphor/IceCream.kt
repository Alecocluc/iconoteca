package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.IceCream: ImageVector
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
                moveTo(206f, 90.83f)
                verticalLineTo(88f)
                arcTo(78f, 78f, 0f, false, false, 50f, 88f)
                verticalLineToRelative(2.83f)
                arcTo(22f, 22f, 0f, false, false, 56f, 134f)
                horizontalLineToRelative(4.52f)
                lineToRelative(62.27f, 109f)
                arcToRelative(6f, 6f, 0f, false, false, 10.42f, 0f)
                lineToRelative(62.27f, -109f)
                horizontalLineTo(200f)
                arcToRelative(22f, 22f, 0f, false, false, 6f, -43.17f)
                close()
                moveTo(128f, 227.91f)
                lineTo(74.34f, 134f)
                horizontalLineTo(98.23f)
                lineTo(140f, 207f)
                close()
                moveTo(136f, 134f)
                lineToRelative(22.85f, 40f)
                lineToRelative(-11.94f, 20.91f)
                lineTo(112.05f, 134f)
                close()
                moveToRelative(29.76f, 27.91f)
                lineTo(149.77f, 134f)
                horizontalLineToRelative(31.89f)
                close()
                moveTo(200f, 122f)
                horizontalLineTo(56f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(88f)
                arcToRelative(66f, 66f, 0f, false, true, 132f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 20f)
                close()
            }
        }.build()
        return _IceCream!!
    }

@Suppress("ObjectPropertyName")
private var _IceCream: ImageVector? = null
