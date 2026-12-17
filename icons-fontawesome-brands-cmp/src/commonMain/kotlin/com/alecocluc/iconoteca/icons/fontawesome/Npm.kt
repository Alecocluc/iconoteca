package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Npm: ImageVector
    get() {
        if (_Npm != null) {
            return _Npm!!
        }
        _Npm = ImageVector.Builder(
            name = "Npm",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 288f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(576f, 160f)
                lineToRelative(0f, 192f)
                lineToRelative(-288f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(576f, 0f)
                close()
                moveTo(160f, 192f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -128f)
                close()
                moveToRelative(160f, 0f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -128f)
                close()
                moveToRelative(224f, 0f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -128f)
                close()
            }
        }.build()
        return _Npm!!
    }

@Suppress("ObjectPropertyName")
private var _Npm: ImageVector? = null
