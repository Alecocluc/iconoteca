package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bandcamp: ImageVector
    get() {
        if (_Bandcamp != null) {
            return _Bandcamp!!
        }
        _Bandcamp = ImageVector.Builder(
            name = "Bandcamp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 18.75f)
                lineToRelative(7.437f, -13.5f)
                horizontalLineTo(24f)
                lineToRelative(-7.438f, 13.5f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Bandcamp!!
    }

@Suppress("ObjectPropertyName")
private var _Bandcamp: ImageVector? = null
