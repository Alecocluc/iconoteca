package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Gitter: ImageVector
    get() {
        if (_Gitter != null) {
            return _Gitter!!
        }
        _Gitter = ImageVector.Builder(
            name = "Gitter",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(66.4f, 322.5f)
                lineToRelative(-50.4f, 0f)
                lineToRelative(0f, -322.5f)
                lineToRelative(50.4f, 0f)
                lineToRelative(0f, 322.5f)
                close()
                moveTo(166.9f, 76.1f)
                lineToRelative(-50.4f, 0f)
                lineToRelative(0f, 435.9f)
                lineToRelative(50.4f, 0f)
                lineToRelative(0f, -435.9f)
                close()
                moveToRelative(100.6f, 0f)
                lineToRelative(-50.4f, 0f)
                lineToRelative(0f, 435.9f)
                lineToRelative(50.4f, 0f)
                lineToRelative(0f, -435.9f)
                close()
                moveTo(368f, 76f)
                lineToRelative(-50.4f, 0f)
                lineToRelative(0f, 247f)
                lineToRelative(50.4f, 0f)
                lineToRelative(0f, -247f)
                close()
            }
        }.build()
        return _Gitter!!
    }

@Suppress("ObjectPropertyName")
private var _Gitter: ImageVector? = null
