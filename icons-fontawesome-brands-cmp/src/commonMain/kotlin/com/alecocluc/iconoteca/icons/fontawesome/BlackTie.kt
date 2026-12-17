package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.BlackTie: ImageVector
    get() {
        if (_BlackTie != null) {
            return _BlackTie!!
        }
        _BlackTie = ImageVector.Builder(
            name = "BlackTie",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineToRelative(0f, 448f)
                lineToRelative(448f, 0f)
                lineToRelative(0f, -448f)
                lineToRelative(-448f, 0f)
                close()
                moveTo(316.5f, 357.2f)
                lineToRelative(-92.5f, 88.7f)
                lineToRelative(-92.5f, -88.7f)
                lineToRelative(64.5f, -184f)
                lineToRelative(-64.5f, -86.6f)
                lineToRelative(184.9f, 0f)
                lineToRelative(-64.4f, 86.6f)
                lineToRelative(64.5f, 184f)
                close()
            }
        }.build()
        return _BlackTie!!
    }

@Suppress("ObjectPropertyName")
private var _BlackTie: ImageVector? = null
