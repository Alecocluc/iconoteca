package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CodeSimple: ImageVector
    get() {
        if (_CodeSimple != null) {
            return _CodeSimple!!
        }
        _CodeSimple = ImageVector.Builder(
            name = "CodeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 68.49f)
                lineTo(25f, 128f)
                lineToRelative(67f, 59.52f)
                arcToRelative(6f, 6f, 0f, true, true, -8f, 9f)
                lineToRelative(-72f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -9f)
                lineToRelative(72f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, 8f, 9f)
                close()
                moveToRelative(152f, 55f)
                lineToRelative(-72f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, -8f, 9f)
                lineTo(231f, 128f)
                lineToRelative(-67f, 59.52f)
                arcToRelative(6f, 6f, 0f, true, false, 8f, 9f)
                lineToRelative(72f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _CodeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CodeSimple: ImageVector? = null
