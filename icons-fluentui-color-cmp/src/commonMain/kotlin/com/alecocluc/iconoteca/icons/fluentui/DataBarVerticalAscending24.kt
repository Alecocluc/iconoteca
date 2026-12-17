package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataBarVerticalAscending24: ImageVector
    get() {
        if (_DataBarVerticalAscending24 != null) {
            return _DataBarVerticalAscending24!!
        }
        _DataBarVerticalAscending24 = ImageVector.Builder(
            name = "DataBarVerticalAscending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(19.91f, -2.53f), end = Offset(31.99f, 3.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.5f, 5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineTo(5.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(9.93f, 3.58f), end = Offset(20.86f, 10.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 9.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(2.72f, 5.38f), end = Offset(11.48f, 12.6f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 13.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _DataBarVerticalAscending24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAscending24: ImageVector? = null
