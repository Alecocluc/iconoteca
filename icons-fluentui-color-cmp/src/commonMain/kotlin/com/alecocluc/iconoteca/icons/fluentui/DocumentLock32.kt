package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentLock32: ImageVector
    get() {
        if (_DocumentLock32 != null) {
            return _DocumentLock32!!
        }
        _DocumentLock32 = ImageVector.Builder(
            name = "DocumentLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(20.4f, 2f), end = Offset(22.71f, 25.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12f)
                lineToRelative(-7f, -3f)
                lineToRelative(-3f, -7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.36f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(27.9151f, 2.894f), radius = 17.438f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(17f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12f)
                lineToRelative(-7f, -3f)
                lineToRelative(-3f, -7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFFB3E0FF), start = Offset(21.98f, 6.17f), end = Offset(19.48f, 10.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 10f)
                verticalLineTo(2f)
                lineToRelative(10f, 10f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFD638), start = Offset(15.52f, 31.15f), end = Offset(1.42f, 21.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 19.5f)
                horizontalLineTo(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2.5f, 22f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 30.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(2f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF944600)),
            ) {
                moveTo(11f, 25f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _DocumentLock32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLock32: ImageVector? = null
