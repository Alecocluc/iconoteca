package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DoneOutline: ImageVector
    get() {
        if (_DoneOutline != null) {
            return _DoneOutline!!
        }
        _DoneOutline = ImageVector.Builder(
            name = "DoneOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.77f, 4.93f)
                lineToRelative(1.4f, 1.4f)
                lineTo(8.43f, 19.07f)
                lineToRelative(-5.6f, -5.6f)
                lineToRelative(1.4f, -1.4f)
                lineToRelative(4.2f, 4.2f)
                lineTo(19.77f, 4.93f)
                moveToRelative(0f, -2.83f)
                lineTo(8.43f, 13.44f)
                lineToRelative(-4.2f, -4.2f)
                lineTo(0f, 13.47f)
                lineToRelative(8.43f, 8.43f)
                lineTo(24f, 6.33f)
                lineTo(19.77f, 2.1f)
                close()
            }
        }.build()
        return _DoneOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DoneOutline: ImageVector? = null
