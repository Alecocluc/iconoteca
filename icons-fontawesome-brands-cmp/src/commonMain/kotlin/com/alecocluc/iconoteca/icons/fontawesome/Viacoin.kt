package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Viacoin: ImageVector
    get() {
        if (_Viacoin != null) {
            return _Viacoin!!
        }
        _Viacoin = ImageVector.Builder(
            name = "Viacoin",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                lineToRelative(-64f, 0f)
                lineToRelative(-80.7f, 192f)
                lineToRelative(-94.5f, 0f)
                lineToRelative(-80.8f, -192f)
                lineToRelative(-64f, 0f)
                lineToRelative(48f, 112f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(68.5f, 0f)
                lineToRelative(13.8f, 32f)
                lineToRelative(-82.3f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(102.8f, 0f)
                lineToRelative(89.2f, 208f)
                lineToRelative(89.2f, -208f)
                lineToRelative(102.8f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-82.3f, 0f)
                lineToRelative(13.8f, -32f)
                lineToRelative(68.5f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-48f, 0f)
                lineToRelative(48f, -112f)
                close()
                moveTo(192f, 336f)
                lineToRelative(-27f, -64f)
                lineToRelative(54f, 0f)
                lineToRelative(-27f, 64f)
                close()
            }
        }.build()
        return _Viacoin!!
    }

@Suppress("ObjectPropertyName")
private var _Viacoin: ImageVector? = null
