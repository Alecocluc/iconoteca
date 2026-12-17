package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DoneAll: ImageVector
    get() {
        if (_DoneAll != null) {
            return _DoneAll!!
        }
        _DoneAll = ImageVector.Builder(
            name = "DoneAll",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 7f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-6.34f, 6.34f)
                lineToRelative(1.41f, 1.41f)
                lineTo(18f, 7f)
                close()
                moveToRelative(4.24f, -1.41f)
                lineTo(11.66f, 16.17f)
                lineTo(7.48f, 12f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(11.66f, 19f)
                lineToRelative(12f, -12f)
                lineToRelative(-1.42f, -1.41f)
                close()
                moveTo(0.41f, 13.41f)
                lineTo(6f, 19f)
                lineToRelative(1.41f, -1.41f)
                lineTo(1.83f, 12f)
                lineTo(0.41f, 13.41f)
                close()
            }
        }.build()
        return _DoneAll!!
    }

@Suppress("ObjectPropertyName")
private var _DoneAll: ImageVector? = null
