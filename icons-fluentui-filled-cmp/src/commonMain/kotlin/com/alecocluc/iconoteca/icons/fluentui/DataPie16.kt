package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataPie16: ImageVector
    get() {
        if (_DataPie16 != null) {
            return _DataPie16!!
        }
        _DataPie16 = ImageVector.Builder(
            name = "DataPie16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(7f, 3.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.54f, -0.5f)
                arcToRelative(6f, 6f, 0f, true, false, 6.52f, 6.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.54f)
                horizontalLineTo(7f)
                verticalLineTo(3.52f)
                close()
            }
        }.build()
        return _DataPie16!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie16: ImageVector? = null
