package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BuildingStore24: ImageVector
    get() {
        if (_BuildingStore24 != null) {
            return _BuildingStore24!!
        }
        _BuildingStore24 = ImageVector.Builder(
            name = "BuildingStore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.31f to Color(0xFF29C3FF), 1f to Color(0xFF0094F0), start = Offset(7.5f, 10.18f), end = Offset(9.68f, 22.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(9.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0067BF), 1f to Color(0xFF003580), start = Offset(6.21f, 14.69f), end = Offset(12.03f, 18.72f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(6f, 13.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(22f)
                horizontalLineTo(6f)
                verticalLineToRelative(-8.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(14.5f, 12.44f), end = Offset(16.33f, 19.02f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(13f, 13.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(17.15f, 2f), end = Offset(17.15f, 6.38f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14f, 6f)
                lineToRelative(-1f, -4f)
                horizontalLineToRelative(4.9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.75f, 0.33f)
                lineToRelative(3.09f, 3.38f)
                arcToRelative(1f, 1f, 0f, false, true, 0.26f, 0.68f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB6F7B), 1f to Color(0xFFD7257D), start = Offset(6.15f, 2f), end = Offset(6.15f, 6.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6.39f)
                arcToRelative(1f, 1f, 0f, false, true, 0.26f, -0.68f)
                lineToRelative(3.1f, -3.38f)
                arcTo(1f, 1f, 0f, false, true, 6.08f, 2f)
                horizontalLineTo(11f)
                lineToRelative(-1f, 4f)
                verticalLineToRelative(2f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6.39f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.3f to Color(0xFFFF9FB2), 1f to Color(0xFFF97DBD), start = Offset(12f, 2f), end = Offset(12f, 6.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 6.18f)
                curveToRelative(0f, -0.12f, 0.02f, -0.24f, 0.06f, -0.34f)
                lineTo(9.5f, 2f)
                horizontalLineToRelative(5f)
                lineToRelative(1.44f, 3.84f)
                curveToRelative(0.04f, 0.1f, 0.06f, 0.22f, 0.06f, 0.34f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6.18f)
                close()
            }
        }.build()
        return _BuildingStore24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingStore24: ImageVector? = null
