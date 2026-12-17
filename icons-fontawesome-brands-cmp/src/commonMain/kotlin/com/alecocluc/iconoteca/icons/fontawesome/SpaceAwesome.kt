package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SpaceAwesome: ImageVector
    get() {
        if (_SpaceAwesome != null) {
            return _SpaceAwesome!!
        }
        _SpaceAwesome = ImageVector.Builder(
            name = "SpaceAwesome",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 256f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 256f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(416f, 96f)
                lineToRelative(0f, 160f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -256f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                close()
                moveTo(320f, 64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 384f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -384f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                close()
                moveToRelative(-32f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _SpaceAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceAwesome: ImageVector? = null
