package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.DotCircle: ImageVector
    get() {
        if (_DotCircle != null) {
            return _DotCircle!!
        }
        _DotCircle = ImageVector.Builder(
            name = "DotCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveToRelative(0f, -464f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, -416f)
                close()
                moveToRelative(0f, 304f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                close()
            }
        }.build()
        return _DotCircle!!
    }

@Suppress("ObjectPropertyName")
private var _DotCircle: ImageVector? = null
