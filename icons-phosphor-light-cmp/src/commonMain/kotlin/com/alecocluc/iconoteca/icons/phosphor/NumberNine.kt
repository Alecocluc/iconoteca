package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberNine: ImageVector
    get() {
        if (_NumberNine != null) {
            return _NumberNine!!
        }
        _NumberNine = ImageVector.Builder(
            name = "NumberNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 42f)
                arcToRelative(54f, 54f, 0f, true, false, 19.94f, 104.17f)
                lineToRelative(-33.17f, 58.88f)
                arcToRelative(6f, 6f, 0f, true, false, 10.46f, 5.89f)
                lineToRelative(49.54f, -88f)
                arcTo(54f, 54f, 0f, false, false, 128f, 42f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, -42f)
                arcTo(42f, 42f, 0f, false, true, 128f, 138f)
                close()
            }
        }.build()
        return _NumberNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberNine: ImageVector? = null
