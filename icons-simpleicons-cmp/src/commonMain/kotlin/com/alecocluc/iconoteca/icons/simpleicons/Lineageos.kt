package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lineageos: ImageVector
    get() {
        if (_Lineageos != null) {
            return _Lineageos!!
        }
        _Lineageos = ImageVector.Builder(
            name = "Lineageos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.64526f, 12.05735f)
                arcToRelative(2.40391f, 2.40391f, 0f, false, false, -1.80293f, 0.7993f)
                lineToRelative(-0.13823f, -0.0541f)
                arcToRelative(17.80096f, 17.80096f, 0f, false, false, -2.86666f, -0.8594f)
                arcToRelative(4.80782f, 4.80782f, 0f, false, false, -9.61565f, 0f)
                horizontalLineToRelative(-0.13221f)
                arcToRelative(17.74687f, 17.74687f, 0f, false, false, -2.7645f, 0.83537f)
                lineToRelative(-0.13822f, 0.05409f)
                arcToRelative(2.40391f, 2.40391f, 0f, true, false, 0.5589f, 1.06974f)
                arcToRelative(16.599f, 16.599f, 0f, false, true, 2.5782f, -0.77526f)
                arcToRelative(4.80782f, 4.80782f, 0f, false, false, 9.35722f, 0f)
                arcToRelative(16.55693f, 16.55693f, 0f, false, true, 2.5782f, 0.76925f)
                arcToRelative(2.40391f, 2.40391f, 0f, true, false, 2.38588f, -1.839f)
                close()
                moveTo(2.41397f, 15.6632f)
                arcToRelative(1.20196f, 1.20196f, 0f, true, true, 1.20196f, -1.20195f)
                arcToRelative(1.20196f, 1.20196f, 0f, false, true, -1.20196f, 1.20195f)
                close()
                moveToRelative(9.61565f, 0f)
                arcToRelative(3.60587f, 3.60587f, 0f, true, true, 3.60586f, -3.60586f)
                arcToRelative(3.60587f, 3.60587f, 0f, false, true, -3.60586f, 3.60586f)
                close()
                moveToRelative(9.61564f, 0f)
                arcToRelative(1.20196f, 1.20196f, 0f, true, true, 1.20196f, -1.20195f)
                arcToRelative(1.20196f, 1.20196f, 0f, false, true, -1.20196f, 1.20195f)
                close()
                moveToRelative(-7.81271f, -3.60586f)
                arcToRelative(1.80293f, 1.80293f, 0f, true, true, -1.80293f, -1.80294f)
                arcToRelative(1.80293f, 1.80293f, 0f, false, true, 1.80293f, 1.80294f)
                close()
            }
        }.build()
        return _Lineageos!!
    }

@Suppress("ObjectPropertyName")
private var _Lineageos: ImageVector? = null
