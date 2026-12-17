package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.O: ImageVector
    get() {
        if (_O != null) {
            return _O!!
        }
        _O = ImageVector.Builder(
            name = "O",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 96f)
                arcToRelative(160f, 160f, 0f, true, false, 0f, 320f)
                arcToRelative(160f, 160f, 0f, true, false, 0f, -320f)
                close()
                moveTo(448f, 256f)
                arcToRelative(224f, 224f, 0f, true, true, -448f, 0f)
                arcToRelative(224f, 224f, 0f, true, true, 448f, 0f)
                close()
            }
        }.build()
        return _O!!
    }

@Suppress("ObjectPropertyName")
private var _O: ImageVector? = null
