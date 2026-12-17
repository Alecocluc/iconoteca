package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlefonts: ImageVector
    get() {
        if (_Googlefonts != null) {
            return _Googlefonts!!
        }
        _Googlefonts = ImageVector.Builder(
            name = "Googlefonts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.8f)
                arcTo(3.6f, 3.6f, 0f, true, false, 4f, 10f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 0f, -7.2f)
                close()
                moveToRelative(7.6f, 0f)
                verticalLineToRelative(18.4f)
                horizontalLineToRelative(7.2f)
                arcToRelative(5.2f, 5.2f, 0f, true, true, 0f, -10.4f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                close()
                moveToRelative(7.2f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(10.4f)
                arcTo(5.2f, 5.2f, 0f, false, false, 24f, 16f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, -5.2f, -5.2f)
                close()
                moveToRelative(-7.7f, -7.206f)
                lineTo(0f, 21.199f)
                horizontalLineToRelative(8.8f)
                lineToRelative(2.3f, -3.64f)
                close()
            }
        }.build()
        return _Googlefonts!!
    }

@Suppress("ObjectPropertyName")
private var _Googlefonts: ImageVector? = null
