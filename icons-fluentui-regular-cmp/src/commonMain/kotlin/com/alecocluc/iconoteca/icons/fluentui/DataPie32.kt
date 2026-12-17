package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataPie32: ImageVector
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
                moveTo(18.05f, 3.01f)
                arcToRelative(1f, 1f, 0f, false, false, -1.05f, 1f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.99f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1.05f)
                arcTo(11.5f, 11.5f, 0f, false, false, 18.05f, 3.01f)
                close()
                moveTo(19f, 13f)
                verticalLineTo(5.12f)
                arcTo(9.5f, 9.5f, 0f, false, true, 26.88f, 13f)
                horizontalLineTo(19f)
                close()
                moveToRelative(-4f, -5.99f)
                arcToRelative(1f, 1f, 0f, false, false, -1.05f, -1f)
                arcTo(11.5f, 11.5f, 0f, true, false, 26f, 18.05f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1.05f)
                horizontalLineTo(17.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineTo(7.01f)
                close()
                moveTo(5f, 17.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 8f, -9.38f)
                verticalLineToRelative(6.38f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(6.38f)
                arcTo(9.5f, 9.5f, 0f, false, true, 5f, 17.5f)
                close()
            }
        }.build()
        return _DataPie32!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie32: ImageVector? = null
