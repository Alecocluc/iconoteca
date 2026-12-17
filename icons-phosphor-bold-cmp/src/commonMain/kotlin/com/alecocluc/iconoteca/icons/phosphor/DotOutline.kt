package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DotOutline: ImageVector
    get() {
        if (_DotOutline != null) {
            return _DotOutline!!
        }
        _DotOutline = ImageVector.Builder(
            name = "DotOutline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 96f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 136f)
                close()
            }
        }.build()
        return _DotOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DotOutline: ImageVector? = null
