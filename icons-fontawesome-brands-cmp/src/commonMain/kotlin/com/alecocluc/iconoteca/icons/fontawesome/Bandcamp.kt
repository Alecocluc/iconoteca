package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bandcamp: ImageVector
    get() {
        if (_Bandcamp != null) {
            return _Bandcamp!!
        }
        _Bandcamp = ImageVector.Builder(
            name = "Bandcamp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveToRelative(48.2f, 326.1f)
                lineToRelative(-181f, 0f)
                lineToRelative(84.7f, -156.1f)
                lineToRelative(181f, 0f)
                lineToRelative(-84.7f, 156.1f)
                close()
            }
        }.build()
        return _Bandcamp!!
    }

@Suppress("ObjectPropertyName")
private var _Bandcamp: ImageVector? = null
