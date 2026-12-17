package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Boardgamegeek: ImageVector
    get() {
        if (_Boardgamegeek != null) {
            return _Boardgamegeek!!
        }
        _Boardgamegeek = ImageVector.Builder(
            name = "Boardgamegeek",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.7f, 4.44f)
                lineToRelative(-2.38f, 0.64f)
                lineTo(19.65f, 0f)
                lineTo(4.53f, 5.56f)
                lineToRelative(0.83f, 6.67f)
                lineToRelative(-1.4f, 1.34f)
                lineTo(8.12f, 24f)
                lineToRelative(8.85f, -3.26f)
                lineToRelative(3.07f, -7.22f)
                lineToRelative(-1.32f, -1.27f)
                lineToRelative(0.98f, -7.81f)
                close()
            }
        }.build()
        return _Boardgamegeek!!
    }

@Suppress("ObjectPropertyName")
private var _Boardgamegeek: ImageVector? = null
