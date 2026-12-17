package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CellularData524: ImageVector
    get() {
        if (_CellularData524 != null) {
            return _CellularData524!!
        }
        _CellularData524 = ImageVector.Builder(
            name = "CellularData524",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.98f)
                verticalLineToRelative(1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.98f)
                verticalLineToRelative(-1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 17f)
                close()
            }
        }.build()
        return _CellularData524!!
    }

@Suppress("ObjectPropertyName")
private var _CellularData524: ImageVector? = null
