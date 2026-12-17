package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Flipboard: ImageVector
    get() {
        if (_Flipboard != null) {
            return _Flipboard!!
        }
        _Flipboard = ImageVector.Builder(
            name = "Flipboard",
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
                moveTo(358.4f, 211.2f)
                lineToRelative(-89.6f, 0f)
                lineToRelative(0f, 89.6f)
                lineToRelative(-89.6f, 0f)
                lineToRelative(0f, 89.6f)
                lineToRelative(-89.6f, 0f)
                lineToRelative(0f, -268.8f)
                lineToRelative(268.8f, 0f)
                lineToRelative(0f, 89.6f)
                close()
            }
        }.build()
        return _Flipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Flipboard: ImageVector? = null
