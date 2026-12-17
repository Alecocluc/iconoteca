package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Gg: ImageVector
    get() {
        if (_Gg != null) {
            return _Gg!!
        }
        _Gg = ImageVector.Builder(
            name = "Gg",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.2f, 230.4f)
                lineToRelative(102.4f, 102.4f)
                lineToRelative(-102.4f, 102.4f)
                lineToRelative(-179.2f, -179.2f)
                lineToRelative(179.2f, -179.2f)
                lineToRelative(44.8f, 44.8f)
                lineToRelative(-25.6f, 25.6f)
                lineToRelative(-19.2f, -19.2f)
                lineToRelative(-128f, 128f)
                lineToRelative(128f, 128f)
                lineToRelative(51.5f, -51.5f)
                lineToRelative(-77.1f, -76.5f)
                lineToRelative(25.6f, -25.6f)
                close()
                moveTo(332.8f, 76.8f)
                lineToRelative(-102.4f, 102.4f)
                lineToRelative(102.4f, 102.4f)
                lineToRelative(25.6f, -25.6f)
                lineToRelative(-77.1f, -76.5f)
                lineToRelative(51.5f, -51.5f)
                lineToRelative(128f, 128f)
                lineToRelative(-128f, 128f)
                lineToRelative(-19.2f, -19.2f)
                lineToRelative(-25.6f, 25.6f)
                lineToRelative(44.8f, 44.8f)
                lineToRelative(179.2f, -179.2f)
                lineToRelative(-179.2f, -179.2f)
                close()
            }
        }.build()
        return _Gg!!
    }

@Suppress("ObjectPropertyName")
private var _Gg: ImageVector? = null
