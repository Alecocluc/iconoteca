package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataTrending24: ImageVector
    get() {
        if (_DataTrending24 != null) {
            return _DataTrending24!!
        }
        _DataTrending24 = ImageVector.Builder(
            name = "DataTrending24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.45f to Color(0xFF9C6CFE), 0.96f to Color(0xFFE656EB), start = Offset(5.42f, 14.5f), end = Offset(24.46f, 7.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2.09f)
                lineToRelative(-3.84f, 3.84f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(6.78f, 13.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(2.54f, -2.55f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineTo(18.5f, 9.4f)
                verticalLineToRelative(2.09f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(19.31f, 4.13f), end = Offset(3.56f, 27.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(13.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 21f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _DataTrending24!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending24: ImageVector? = null
