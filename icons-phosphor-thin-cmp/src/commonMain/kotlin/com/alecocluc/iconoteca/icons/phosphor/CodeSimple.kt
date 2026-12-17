package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CodeSimple: ImageVector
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
                moveTo(90.66f, 67f)
                lineTo(22f, 128f)
                lineToRelative(68.64f, 61f)
                arcToRelative(4f, 4f, 0f, false, true, -5.32f, 6f)
                lineToRelative(-72f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -6f)
                lineToRelative(72f, -64f)
                arcToRelative(4f, 4f, 0f, true, true, 5.32f, 6f)
                close()
                moveToRelative(152f, 58f)
                lineToRelative(-72f, -64f)
                arcToRelative(4f, 4f, 0f, true, false, -5.32f, 6f)
                lineTo(234f, 128f)
                lineToRelative(-68.64f, 61f)
                arcToRelative(4f, 4f, 0f, false, false, 5.32f, 6f)
                lineToRelative(72f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _CodeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CodeSimple: ImageVector? = null
