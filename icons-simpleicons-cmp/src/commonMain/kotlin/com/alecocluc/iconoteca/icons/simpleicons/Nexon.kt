package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nexon: ImageVector
    get() {
        if (_Nexon != null) {
            return _Nexon!!
        }
        _Nexon = ImageVector.Builder(
            name = "Nexon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.714f, 15.358f)
                verticalLineTo(0f)
                lineTo(0f, 5.697f)
                verticalLineToRelative(15.358f)
                lineTo(13.29f, 24f)
                lineTo(24f, 18.303f)
                close()
                moveToRelative(-9.495f, -1.219f)
                lineToRelative(7.291f, 1.568f)
                lineToRelative(-7.291f, 3.832f)
                close()
                moveToRelative(11.895f, 8.578f)
                lineTo(2.35f, 20.327f)
                lineToRelative(7.454f, -3.926f)
                lineToRelative(10.846f, 2.406f)
                close()
            }
        }.build()
        return _Nexon!!
    }

@Suppress("ObjectPropertyName")
private var _Nexon: ImageVector? = null
