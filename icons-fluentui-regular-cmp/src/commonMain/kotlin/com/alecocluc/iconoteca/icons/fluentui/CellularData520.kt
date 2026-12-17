package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularData520: ImageVector
    get() {
        if (_CellularData520 != null) {
            return _CellularData520!!
        }
        _CellularData520 = ImageVector.Builder(
            name = "CellularData520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _CellularData520!!
    }

@Suppress("ObjectPropertyName")
private var _CellularData520: ImageVector? = null
