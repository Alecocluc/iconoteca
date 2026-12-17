package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Litecoin: ImageVector
    get() {
        if (_Litecoin != null) {
            return _Litecoin!!
        }
        _Litecoin = ImageVector.Builder(
            name = "Litecoin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(-0.2617f, 3.6777f)
                horizontalLineToRelative(2.584f)
                arcToRelative(0.3425f, 0.3425f, 0f, false, true, 0.33f, 0.4356f)
                lineToRelative(-2.0312f, 6.918f)
                lineToRelative(1.9062f, -0.582f)
                lineToRelative(-0.4082f, 1.3847f)
                lineToRelative(-1.9238f, 0.5605f)
                lineToRelative(-1.248f, 4.213f)
                horizontalLineToRelative(6.6757f)
                arcToRelative(0.3425f, 0.3425f, 0f, false, true, 0.3282f, 0.4374f)
                lineToRelative(-0.582f, 2f)
                arcToRelative(0.4586f, 0.4586f, 0f, false, true, -0.4395f, 0.3301f)
                horizontalLineTo(6.7324f)
                lineToRelative(1.7227f, -5.8223f)
                lineToRelative(-1.9063f, 0.5801f)
                lineToRelative(0.42f, -1.3613f)
                lineToRelative(1.9101f, -0.58f)
                lineToRelative(2.4219f, -8.1798f)
                arcToRelative(0.4557f, 0.4557f, 0f, false, true, 0.4375f, -0.334f)
                close()
            }
        }.build()
        return _Litecoin!!
    }

@Suppress("ObjectPropertyName")
private var _Litecoin: ImageVector? = null
