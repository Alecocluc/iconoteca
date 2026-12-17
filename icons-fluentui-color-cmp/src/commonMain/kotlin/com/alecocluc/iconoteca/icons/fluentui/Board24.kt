package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Board24: ImageVector
    get() {
        if (_Board24 != null) {
            return _Board24!!
        }
        _Board24 = ImageVector.Builder(
            name = "Board24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF52D17C), start = Offset(7.67f, 11.45f), end = Offset(12.72f, 23.56f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12f, 15f)
                lineToRelative(4.5f, -1f)
                lineToRelative(4.5f, 1f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(12f)
                lineToRelative(-1f, -3f)
                lineToRelative(1f, -3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF309C61), start = Offset(13f, 4.33f), end = Offset(20.1f, 13.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21f, 6.07f)
                verticalLineTo(15f)
                horizontalLineToRelative(-9f)
                lineToRelative(-1f, -6f)
                lineToRelative(1f, -6f)
                horizontalLineToRelative(5.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(4.29f, 10.05f), end = Offset(11.75f, 17.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 9f)
                verticalLineToRelative(12f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.06f)
                lineTo(3f, 17.75f)
                verticalLineTo(9f)
                lineToRelative(4.5f, -1f)
                lineTo(12f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF64DE89), start = Offset(4.29f, 4.2f), end = Offset(6.65f, 10.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 3f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _Board24!!
    }

@Suppress("ObjectPropertyName")
private var _Board24: ImageVector? = null
