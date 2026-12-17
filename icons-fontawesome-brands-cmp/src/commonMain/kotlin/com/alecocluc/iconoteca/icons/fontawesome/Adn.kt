package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Adn: ImageVector
    get() {
        if (_Adn != null) {
            return _Adn!!
        }
        _Adn = ImageVector.Builder(
            name = "Adn",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 167.5f)
                lineToRelative(64.9f, 98.8f)
                lineToRelative(-129.8f, 0f)
                lineToRelative(64.9f, -98.8f)
                close()
                moveTo(8f, 256f)
                arcToRelative(248f, 248f, 0f, true, true, 496f, 0f)
                arcToRelative(248f, 248f, 0f, true, true, -496f, 0f)
                close()
                moveToRelative(396.2f, 82.7f)
                lineToRelative(-148.2f, -223.2f)
                lineToRelative(-148.2f, 223.2f)
                lineToRelative(30.4f, 0f)
                lineToRelative(33.6f, -51.7f)
                lineToRelative(168.6f, 0f)
                lineToRelative(33.6f, 51.7f)
                lineToRelative(30.2f, 0f)
                close()
            }
        }.build()
        return _Adn!!
    }

@Suppress("ObjectPropertyName")
private var _Adn: ImageVector? = null
