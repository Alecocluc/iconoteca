package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BuildingStore20: ImageVector
    get() {
        if (_BuildingStore20 != null) {
            return _BuildingStore20!!
        }
        _BuildingStore20 = ImageVector.Builder(
            name = "BuildingStore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.31f to Color(0xFF29C3FF), 1f to Color(0xFF0094F0), start = Offset(6.5f, 8f), end = Offset(8.5f, 18.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(5.18f, 12.31f), end = Offset(9.81f, 15.75f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(5f, 11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(12.2f, 10.56f), end = Offset(13.66f, 15.82f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(11f, 11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(5f, 2f), end = Offset(5f, 5.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.6f, 2.18f)
                lineTo(2.13f, 5.15f)
                arcTo(0.55f, 0.55f, 0f, false, false, 2f, 5.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-0.5f)
                lineToRelative(1f, -3.5f)
                horizontalLineTo(4.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(14.5f, 2f), end = Offset(14.5f, 5.5f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(11.5f, 2f)
                lineToRelative(1f, 3.5f)
                horizontalLineTo(12f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(5.5f)
                arcToRelative(0.55f, 0.55f, 0f, false, false, -0.13f, -0.35f)
                lineTo(15.4f, 2.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, -0.18f)
                horizontalLineTo(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.3f to Color(0xFFFF9FB2), 1f to Color(0xFFF97DBD), start = Offset(10f, 2f), end = Offset(10f, 5.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.1f, 2f)
                lineTo(7f, 5.5f)
                verticalLineToRelative(1.75f)
                curveTo(7f, 8.77f, 8.34f, 10f, 10f, 10f)
                reflectiveCurveToRelative(3f, -1.23f, 3f, -2.75f)
                verticalLineTo(5.5f)
                lineTo(11.9f, 2f)
                horizontalLineTo(8.1f)
                close()
            }
        }.build()
        return _BuildingStore20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingStore20: ImageVector? = null
