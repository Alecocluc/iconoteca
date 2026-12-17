package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bulma: ImageVector
    get() {
        if (_Bulma != null) {
            return _Bulma!!
        }
        _Bulma = ImageVector.Builder(
            name = "Bulma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 0f)
                lineToRelative(-6f, 6f)
                lineToRelative(-1.5f, 10.5f)
                lineToRelative(7.5f, 7.5f)
                lineToRelative(9f, -6f)
                lineToRelative(-6f, -6f)
                lineToRelative(4.5f, -4.5f)
                lineToRelative(-7.5f, -7.5f)
                close()
            }
        }.build()
        return _Bulma!!
    }

@Suppress("ObjectPropertyName")
private var _Bulma: ImageVector? = null
