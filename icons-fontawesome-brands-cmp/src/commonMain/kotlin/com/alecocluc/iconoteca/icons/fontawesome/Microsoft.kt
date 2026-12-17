package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Microsoft: ImageVector
    get() {
        if (_Microsoft != null) {
            return _Microsoft!!
        }
        _Microsoft = ImageVector.Builder(
            name = "Microsoft",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineToRelative(214.6f, 0f)
                lineToRelative(0f, 214.6f)
                lineToRelative(-214.6f, 0f)
                lineToRelative(0f, -214.6f)
                close()
                moveToRelative(233.4f, 0f)
                lineToRelative(214.6f, 0f)
                lineToRelative(0f, 214.6f)
                lineToRelative(-214.6f, 0f)
                lineToRelative(0f, -214.6f)
                close()
                moveTo(0f, 265.4f)
                lineToRelative(214.6f, 0f)
                lineToRelative(0f, 214.6f)
                lineToRelative(-214.6f, 0f)
                lineToRelative(0f, -214.6f)
                close()
                moveToRelative(233.4f, 0f)
                lineToRelative(214.6f, 0f)
                lineToRelative(0f, 214.6f)
                lineToRelative(-214.6f, 0f)
                lineToRelative(0f, -214.6f)
                close()
            }
        }.build()
        return _Microsoft!!
    }

@Suppress("ObjectPropertyName")
private var _Microsoft: ImageVector? = null
