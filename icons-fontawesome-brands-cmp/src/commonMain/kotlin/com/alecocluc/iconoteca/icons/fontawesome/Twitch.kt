package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Twitch: ImageVector
    get() {
        if (_Twitch != null) {
            return _Twitch!!
        }
        _Twitch = ImageVector.Builder(
            name = "Twitch",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(359.4f, 103.5f)
                lineToRelative(-38.6f, 0f)
                lineToRelative(0f, 109.7f)
                lineToRelative(38.6f, 0f)
                lineToRelative(0f, -109.7f)
                close()
                moveTo(253.2f, 103f)
                lineToRelative(-38.6f, 0f)
                lineToRelative(0f, 109.8f)
                lineToRelative(38.6f, 0f)
                lineToRelative(0f, -109.8f)
                close()
                moveTo(89f, 0f)
                lineToRelative(-96.5f, 91.4f)
                lineToRelative(0f, 329.2f)
                lineToRelative(115.8f, 0f)
                lineToRelative(0f, 91.4f)
                lineToRelative(96.5f, -91.4f)
                lineToRelative(77.3f, 0f)
                lineToRelative(173.8f, -164.6f)
                lineToRelative(0f, -256f)
                lineToRelative(-366.9f, 0f)
                close()
                moveTo(417.3f, 237.8f)
                lineToRelative(-77.2f, 73.1f)
                lineToRelative(-77.2f, 0f)
                lineToRelative(-67.6f, 64f)
                lineToRelative(0f, -64f)
                lineToRelative(-86.9f, 0f)
                lineToRelative(0f, -274.3f)
                lineToRelative(308.9f, 0f)
                lineToRelative(0f, 201.2f)
                close()
            }
        }.build()
        return _Twitch!!
    }

@Suppress("ObjectPropertyName")
private var _Twitch: ImageVector? = null
