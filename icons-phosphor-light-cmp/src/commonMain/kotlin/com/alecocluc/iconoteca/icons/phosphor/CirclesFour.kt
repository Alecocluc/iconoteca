package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CirclesFour: ImageVector
    get() {
        if (_CirclesFour != null) {
            return _CirclesFour!!
        }
        _CirclesFour = ImageVector.Builder(
            name = "CirclesFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 42f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 80f, 42f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 80f, 106f)
                close()
                moveToRelative(96f, 12f)
                arcToRelative(38f, 38f, 0f, true, false, -38f, -38f)
                arcTo(38f, 38f, 0f, false, false, 176f, 118f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 54f)
                close()
                moveTo(80f, 138f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 80f, 138f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 80f, 202f)
                close()
                moveToRelative(96f, -64f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 176f, 138f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 202f)
                close()
            }
        }.build()
        return _CirclesFour!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesFour: ImageVector? = null
