package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataPie32: ImageVector
    get() {
        if (_DataPie32 != null) {
            return _DataPie32!!
        }
        _DataPie32 = ImageVector.Builder(
            name = "DataPie32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.31f, 3.29f)
                arcToRelative(1f, 1f, 0f, false, true, 0.74f, -0.28f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 10.94f, 10.94f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1.05f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0.31f, -0.72f)
                close()
                moveToRelative(-2.62f, 3f)
                arcTo(1f, 1f, 0f, false, true, 15f, 7f)
                verticalLineToRelative(7.49f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(7.49f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1.05f)
                arcTo(11.5f, 11.5f, 0f, true, true, 13.95f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.74f, 0.28f)
                close()
            }
        }.build()
        return _DataPie32!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie32: ImageVector? = null
