package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberEight: ImageVector
    get() {
        if (_NumberEight != null) {
            return _NumberEight!!
        }
        _NumberEight = ImageVector.Builder(
            name = "NumberEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147.08f, 119.64f)
                arcToRelative(44f, 44f, 0f, true, false, -38.16f, 0f)
                arcToRelative(52f, 52f, 0f, true, false, 38.16f, 0f)
                close()
                moveTo(92f, 80f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 92f, 80f)
                close()
                moveToRelative(36f, 132f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _NumberEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberEight: ImageVector? = null
