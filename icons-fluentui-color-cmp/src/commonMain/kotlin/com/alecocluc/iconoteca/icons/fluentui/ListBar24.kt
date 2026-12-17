package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ListBar24: ImageVector
    get() {
        if (_ListBar24 != null) {
            return _ListBar24!!
        }
        _ListBar24 = ImageVector.Builder(
            name = "ListBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(5.47f, 0.43f), end = Offset(20.94f, 19.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 21f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                lineToRelative(-0.5f, 2.5f)
                lineTo(8f, 21f)
                close()
                moveToRelative(0f, -6.5f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                lineTo(7.5f, 12f)
                lineToRelative(0.5f, 2.5f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                lineToRelative(-0.5f, 2.5f)
                lineTo(8f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(4.19f, 5.39f), end = Offset(11.75f, 8.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8f, 3f)
                verticalLineToRelative(5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, 13f)
                verticalLineToRelative(5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _ListBar24!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar24: ImageVector? = null
