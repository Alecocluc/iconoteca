package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Camera24: ImageVector
    get() {
        if (_Camera24 != null) {
            return _Camera24!!
        }
        _Camera24 = ImageVector.Builder(
            name = "Camera24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-1.1276f, 3.267f), radius = 29.8616f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineTo(7f)
                lineToRelative(1.33f, -2f)
                curveToRelative(0.42f, -0.62f, 1.12f, -1f, 1.87f, -1f)
                horizontalLineToRelative(3.6f)
                curveToRelative(0.75f, 0f, 1.45f, 0.38f, 1.87f, 1f)
                lineTo(17f, 5f)
                horizontalLineToRelative(1.75f)
                curveTo(20.55f, 5f, 22f, 6.46f, 22f, 8.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), center = Offset(14.5f, 14.1f), radius = 6.9272f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineTo(7f)
                lineToRelative(1.33f, -2f)
                curveToRelative(0.42f, -0.62f, 1.12f, -1f, 1.87f, -1f)
                horizontalLineToRelative(3.6f)
                curveToRelative(0.75f, 0f, 1.45f, 0.38f, 1.87f, 1f)
                lineTo(17f, 5f)
                horizontalLineToRelative(1.75f)
                curveTo(20.55f, 5f, 22f, 6.46f, 22f, 8.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFDECBFF), start = Offset(9.19f, 8f), end = Offset(13.69f, 18.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 17f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFF3BD5FF), 1f to Color(0xFF2052CB), center = Offset(8f, 8f), radius = 8.5147f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 12.5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF08AF4), 1f to Color(0xFFF462AB), start = Offset(17f, 7.75f), end = Offset(20f, 10f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _Camera24!!
    }

@Suppress("ObjectPropertyName")
private var _Camera24: ImageVector? = null
