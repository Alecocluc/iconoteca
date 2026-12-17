package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BuildingStore16: ImageVector
    get() {
        if (_BuildingStore16 != null) {
            return _BuildingStore16!!
        }
        _BuildingStore16 = ImageVector.Builder(
            name = "BuildingStore16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.31f to Color(0xFF29C3FF), 1f to Color(0xFF0094F0), start = Offset(5f, 6.82f), end = Offset(6.57f, 15.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(4.14f, 10.13f), end = Offset(8.02f, 12.81f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(4f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                verticalLineTo(9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(9.9f, 8.67f), end = Offset(11f, 12.61f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(9f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(4.04f, 1f), end = Offset(4.04f, 4.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 2.5f)
                verticalLineTo(1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, 0.11f)
                lineToRelative(-2.5f, 2f)
                curveToRelative(-0.12f, 0.1f, -0.17f, 0.24f, -0.18f, 0.39f)
                horizontalLineTo(1.5f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-2f)
                lineToRelative(-0.42f, -0.08f)
                lineTo(7f, 2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(11.54f, 1f), end = Offset(11.54f, 4.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 3.5f)
                curveToRelative(-0.02f, -0.15f, -0.07f, -0.3f, -0.19f, -0.39f)
                lineToRelative(-2.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, -0.11f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                lineToRelative(0.92f, 0.92f)
                lineToRelative(-0.42f, 0.08f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.3f to Color(0xFFFF9FB2), 1f to Color(0xFFF97DBD), start = Offset(8f, 1f), end = Offset(8f, 4.06f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(9.5f, 1f)
                lineToRelative(1f, 2.5f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-2f)
                lineToRelative(1f, -2.5f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _BuildingStore16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingStore16: ImageVector? = null
