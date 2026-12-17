package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Plumbing: ImageVector
    get() {
        if (_Plumbing != null) {
            return _Plumbing!!
        }
        _Plumbing = ImageVector.Builder(
            name = "Plumbing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.16f, 5.64f)
                lineToRelative(3.54f, 3.54f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineTo(16.16f, 1.4f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(2.12f, -2.12f)
                close()
                moveTo(4.842f, 12.708f)
                lineToRelative(3.535f, -3.535f)
                lineToRelative(2.122f, 2.12f)
                lineToRelative(-3.536f, 3.536f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.45f, 7.76f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-4.25f, -4.24f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(4.24f, 4.24f)
                lineToRelative(-8.49f, 8.49f)
                lineToRelative(2.83f, 2.83f)
                lineTo(16.86f, 12f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-3.53f, -3.54f)
                close()
            }
        }.build()
        return _Plumbing!!
    }

@Suppress("ObjectPropertyName")
private var _Plumbing: ImageVector? = null
