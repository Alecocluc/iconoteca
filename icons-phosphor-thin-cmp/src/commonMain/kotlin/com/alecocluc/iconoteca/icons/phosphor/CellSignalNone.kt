package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CellSignalNone: ImageVector
    get() {
        if (_CellSignalNone != null) {
            return _CellSignalNone!!
        }
        _CellSignalNone = ImageVector.Builder(
            name = "CellSignalNone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 192f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _CellSignalNone!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalNone: ImageVector? = null
