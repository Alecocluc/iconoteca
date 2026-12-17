package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberNine: ImageVector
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
                moveTo(128f, 44f)
                arcToRelative(52f, 52f, 0f, true, false, 24.74f, 97.73f)
                lineTo(116.51f, 206f)
                arcToRelative(4f, 4f, 0f, false, false, 7f, 3.92f)
                lineTo(173f, 122f)
                arcTo(52f, 52f, 0f, false, false, 128f, 44f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 140f)
                close()
            }
        }.build()
        return _NumberNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberNine: ImageVector? = null
