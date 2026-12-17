package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tidal: ImageVector
    get() {
        if (_Tidal != null) {
            return _Tidal!!
        }
        _Tidal = ImageVector.Builder(
            name = "Tidal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.012f, 3.992f)
                lineTo(8.008f, 7.996f)
                lineTo(4.004f, 3.992f)
                lineTo(0f, 7.996f)
                lineTo(4.004f, 12f)
                lineToRelative(4.004f, -4.004f)
                lineTo(12.012f, 12f)
                lineToRelative(-4.004f, 4.004f)
                lineToRelative(4.004f, 4.004f)
                lineToRelative(4.004f, -4.004f)
                lineTo(12.012f, 12f)
                lineToRelative(4.004f, -4.004f)
                lineToRelative(-4.004f, -4.004f)
                close()
                moveTo(16.042f, 7.996f)
                lineToRelative(3.979f, -3.979f)
                lineTo(24f, 7.996f)
                lineToRelative(-3.979f, 3.979f)
                close()
            }
        }.build()
        return _Tidal!!
    }

@Suppress("ObjectPropertyName")
private var _Tidal: ImageVector? = null
