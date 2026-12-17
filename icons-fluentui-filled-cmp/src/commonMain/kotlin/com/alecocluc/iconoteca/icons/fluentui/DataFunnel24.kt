package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataFunnel24: ImageVector
    get() {
        if (_DataFunnel24 != null) {
            return _DataFunnel24!!
        }
        _DataFunnel24 = ImageVector.Builder(
            name = "DataFunnel24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 7.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, -5.5f)
                horizontalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-2f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, -5.5f)
                horizontalLineTo(6.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 5.5f)
                horizontalLineToRelative(10.5f)
                close()
                moveTo(17f, 18.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14.25f, 16f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 5.5f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 18.75f)
                close()
            }
        }.build()
        return _DataFunnel24!!
    }

@Suppress("ObjectPropertyName")
private var _DataFunnel24: ImageVector? = null
