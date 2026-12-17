package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Houzz: ImageVector
    get() {
        if (_Houzz != null) {
            return _Houzz!!
        }
        _Houzz = ImageVector.Builder(
            name = "Houzz",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 330.7f)
                lineToRelative(-104.6f, 0f)
                lineToRelative(0f, 149.3f)
                lineToRelative(-154.3f, 0f)
                lineToRelative(0f, -448f)
                lineToRelative(109.5f, 0f)
                lineToRelative(0f, 104.5f)
                lineToRelative(305.1f, 85.6f)
                lineToRelative(0f, 257.9f)
                lineToRelative(-155.7f, 0f)
                lineToRelative(0f, -149.3f)
                close()
            }
        }.build()
        return _Houzz!!
    }

@Suppress("ObjectPropertyName")
private var _Houzz: ImageVector? = null
