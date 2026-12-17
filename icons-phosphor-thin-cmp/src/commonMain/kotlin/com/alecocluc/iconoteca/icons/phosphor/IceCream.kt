package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.IceCream: ImageVector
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
                moveTo(204f, 92.4f)
                verticalLineTo(88f)
                arcTo(76f, 76f, 0f, false, false, 52f, 88f)
                verticalLineToRelative(4.4f)
                arcTo(20f, 20f, 0f, false, false, 56f, 132f)
                horizontalLineToRelative(5.68f)
                lineToRelative(62.85f, 110f)
                arcToRelative(4f, 4f, 0f, false, false, 6.94f, 0f)
                lineToRelative(62.85f, -110f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 4f, -39.6f)
                close()
                moveTo(128f, 231.94f)
                lineTo(70.89f, 132f)
                horizontalLineToRelative(28.5f)
                lineToRelative(42.86f, 75f)
                close()
                moveTo(137.11f, 132f)
                lineToRelative(24f, 42f)
                lineToRelative(-14.25f, 24.94f)
                lineTo(108.61f, 132f)
                close()
                moveToRelative(28.6f, 33.94f)
                lineTo(146.32f, 132f)
                horizontalLineToRelative(38.79f)
                close()
                moveTo(200f, 124f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(88f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
            }
        }.build()
        return _IceCream!!
    }

@Suppress("ObjectPropertyName")
private var _IceCream: ImageVector? = null
