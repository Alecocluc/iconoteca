package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Vuejs: ImageVector
    get() {
        if (_Vuejs != null) {
            return _Vuejs!!
        }
        _Vuejs = ImageVector.Builder(
            name = "Vuejs",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356.9f, 64.3f)
                lineToRelative(-76.9f, 0f)
                lineToRelative(-56f, 88.6f)
                lineToRelative(-48f, -88.6f)
                lineToRelative(-176f, 0f)
                lineToRelative(224f, 383.7f)
                lineToRelative(224f, -383.7f)
                lineToRelative(-91.1f, 0f)
                close()
                moveTo(55.7f, 96.3f)
                lineToRelative(53.8f, 0f)
                lineToRelative(114.5f, 198.2f)
                lineToRelative(114.4f, -198.2f)
                lineToRelative(53.8f, 0f)
                lineToRelative(-168.2f, 288.2f)
                lineToRelative(-168.3f, -288.2f)
                close()
            }
        }.build()
        return _Vuejs!!
    }

@Suppress("ObjectPropertyName")
private var _Vuejs: ImageVector? = null
