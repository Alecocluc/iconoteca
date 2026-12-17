package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataBarVerticalAscending20: ImageVector
    get() {
        if (_DataBarVerticalAscending20 != null) {
            return _DataBarVerticalAscending20!!
        }
        _DataBarVerticalAscending20 = ImageVector.Builder(
            name = "DataBarVerticalAscending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(16.47f, -1.3f), end = Offset(26.66f, 4.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(8.39f, 3.31f), end = Offset(17.44f, 9.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(2.75f, 4.5f), end = Offset(9.86f, 11.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _DataBarVerticalAscending20!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAscending20: ImageVector? = null
