package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Vault20: ImageVector
    get() {
        if (_Vault20 != null) {
            return _Vault20!!
        }
        _Vault20 = ImageVector.Builder(
            name = "Vault20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.01f to Color(0xFF88E06C), 1f to Color(0xFF0078D4), start = Offset(1.5f, 3f), end = Offset(8.48f, 20.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(12.86f, 10.6f), radius = 3.7314f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.02f to Color(0xB24A43CB), 1f to Color(0x004A43CB), center = Offset(6.57f, 10.6f), radius = 3.6f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(9.94f, 7.59f), end = Offset(10.77f, 12.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.35f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.63f, 0.63f)
                arcToRelative(2f, 2f, 0f, false, false, -2.04f, 0f)
                lineToRelative(-0.63f, -0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.63f, 0.63f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.04f)
                lineToRelative(-0.63f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.63f, -0.63f)
                arcToRelative(2f, 2f, 0f, false, false, 2.04f, 0f)
                lineToRelative(0.63f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.63f, -0.63f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.04f)
                lineToRelative(0.63f, -0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(12f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(5.09f, 7.11f), end = Offset(8.37f, 10.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Vault20!!
    }

@Suppress("ObjectPropertyName")
private var _Vault20: ImageVector? = null
