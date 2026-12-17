package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderNeuter: ImageVector
    get() {
        if (_GenderNeuter != null) {
            return _GenderNeuter!!
        }
        _GenderNeuter = ImageVector.Builder(
            name = "GenderNeuter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 104f)
                arcToRelative(78f, 78f, 0f, true, false, -84f, 77.75f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(181.75f)
                arcTo(78.09f, 78.09f, 0f, false, false, 206f, 104f)
                close()
                moveToRelative(-78f, 66f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, -66f)
                arcTo(66.08f, 66.08f, 0f, false, true, 128f, 170f)
                close()
            }
        }.build()
        return _GenderNeuter!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNeuter: ImageVector? = null
