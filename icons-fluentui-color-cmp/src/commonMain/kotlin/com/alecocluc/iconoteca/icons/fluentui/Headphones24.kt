package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headphones24: ImageVector
    get() {
        if (_Headphones24 != null) {
            return _Headphones24!!
        }
        _Headphones24 = ImageVector.Builder(
            name = "Headphones24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-3.43f, 3f), end = Offset(-0.86f, 13.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(2f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(17.75f, 14f), end = Offset(17.75f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 14f)
                verticalLineToRelative(7.6f)
                curveToRelative(0.44f, 0.25f, 0.95f, 0.4f, 1.5f, 0.4f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(17.75f, 14f), end = Offset(17.75f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.5f, 21.6f)
                verticalLineTo(14f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1.06f, -0.15f, 1.5f, -0.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(3f, 14f), end = Offset(3f, 21.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 19f)
                arcToRelative(3f, 3f, 0f, false, false, 2f, 2.83f)
                verticalLineTo(14f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(3f, 14f), end = Offset(3f, 21.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 19f)
                arcToRelative(3f, 3f, 0f, false, true, -2f, 2.83f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Headphones24!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones24: ImageVector? = null
