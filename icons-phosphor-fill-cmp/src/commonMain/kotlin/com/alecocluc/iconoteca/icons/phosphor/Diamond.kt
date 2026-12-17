package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 128f)
                arcToRelative(15.85f, 15.85f, 0f, false, true, -4.67f, 11.28f)
                lineToRelative(-96.05f, 96.06f)
                arcToRelative(16f, 16f, 0f, false, true, -22.56f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.56f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, true, 22.56f, 0f)
                lineToRelative(96.05f, 96.06f)
                arcTo(15.85f, 15.85f, 0f, false, true, 240f, 128f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
