package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FilterHdr: ImageVector
    get() {
        if (_FilterHdr != null) {
            return _FilterHdr!!
        }
        _FilterHdr = ImageVector.Builder(
            name = "FilterHdr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14f, 6f)
                lineToRelative(-3.75f, 5f)
                lineToRelative(2.85f, 3.8f)
                lineToRelative(-1.6f, 1.2f)
                curveTo(9.81f, 13.75f, 7f, 10f, 7f, 10f)
                lineToRelative(-6f, 8f)
                horizontalLineToRelative(22f)
                lineTo(14f, 6f)
                close()
            }
        }.build()
        return _FilterHdr!!
    }

@Suppress("ObjectPropertyName")
private var _FilterHdr: ImageVector? = null
