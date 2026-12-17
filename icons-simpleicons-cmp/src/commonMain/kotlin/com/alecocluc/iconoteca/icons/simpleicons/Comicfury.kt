package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Comicfury: ImageVector
    get() {
        if (_Comicfury != null) {
            return _Comicfury!!
        }
        _Comicfury = ImageVector.Builder(
            name = "Comicfury",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 6.959f)
                lineToRelative(1.899f, -3.256f)
                lineToRelative(2.725f, 2.736f)
                lineToRelative(2.973f, -0.204f)
                lineTo(9.3f, 3.297f)
                lineToRelative(2.213f, 2.693f)
                lineToRelative(8.655f, -0.252f)
                lineToRelative(0.406f, -1.085f)
                lineTo(24f, 5.128f)
                verticalLineToRelative(5.268f)
                lineToRelative(-11.248f, 3.526f)
                lineToRelative(-1.085f, 6.781f)
                horizontalLineTo(0f)
                verticalLineTo(6.959f)
                close()
                moveToRelative(2.195f, -0.748f)
                lineTo(1.041f, 8.137f)
                lineToRelative(1.75f, 1.748f)
                lineToRelative(1.133f, -1.948f)
                lineToRelative(-1.729f, -1.726f)
                close()
                moveToRelative(7.409f, -0.448f)
                lineTo(8.48f, 7.546f)
                lineToRelative(1.224f, 1.598f)
                lineToRelative(1.137f, -1.766f)
                lineToRelative(-1.237f, -1.615f)
                close()
                moveToRelative(3.901f, 3.751f)
                lineToRelative(-1.992f, 0.349f)
                lineToRelative(0.997f, 2.025f)
                lineToRelative(0.995f, -2.374f)
                close()
                moveToRelative(3.319f, -0.565f)
                lineToRelative(-1.992f, 0.348f)
                lineToRelative(0.996f, 2.025f)
                lineToRelative(0.996f, -2.373f)
                close()
                moveToRelative(3.228f, -0.611f)
                lineToRelative(-1.991f, 0.349f)
                lineToRelative(0.996f, 2.025f)
                lineToRelative(0.995f, -2.374f)
                close()
                moveToRelative(3.183f, -0.566f)
                lineToRelative(-1.992f, 0.349f)
                lineToRelative(0.996f, 2.025f)
                lineToRelative(0.996f, -2.374f)
                close()
            }
        }.build()
        return _Comicfury!!
    }

@Suppress("ObjectPropertyName")
private var _Comicfury: ImageVector? = null
