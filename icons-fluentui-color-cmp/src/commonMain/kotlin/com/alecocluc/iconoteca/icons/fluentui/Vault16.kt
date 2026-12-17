package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Vault16: ImageVector
    get() {
        if (_Vault16 != null) {
            return _Vault16!!
        }
        _Vault16 = ImageVector.Builder(
            name = "Vault16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.01f to Color(0xFF88E06C), 1f to Color(0xFF0078D4), start = Offset(0.56f, 2.17f), end = Offset(6.18f, 17.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(10.5f, 8.5f), radius = 3.2016f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.02f to Color(0xB24A43CB), 1f to Color(0x004A43CB), center = Offset(5f, 8.5f), radius = 3f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB9C0C7), start = Offset(8.5f, 6.5f), end = Offset(18.09f, 3.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.35f, 8.65f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -1.3f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.3f, 0f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1.3f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, 0f)
                lineToRelative(0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.5f, -0.5f)
                close()
                moveTo(10f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFB9C0C7), start = Offset(4.13f, 6.5f), end = Offset(6.72f, 6.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Vault16!!
    }

@Suppress("ObjectPropertyName")
private var _Vault16: ImageVector? = null
