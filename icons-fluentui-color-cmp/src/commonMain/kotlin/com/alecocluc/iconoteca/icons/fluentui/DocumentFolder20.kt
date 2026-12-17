package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentFolder20: ImageVector
    get() {
        if (_DocumentFolder20 != null) {
            return _DocumentFolder20!!
        }
        _DocumentFolder20 = ImageVector.Builder(
            name = "DocumentFolder20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 1f to Color(0xFF9C6CFE), start = Offset(17.5f, 19.5f), end = Offset(19.69f, 5.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.34f to Color(0x005750E2), 1f to Color(0xFF5750E2), start = Offset(16f, 8.5f), end = Offset(13.5f, 8.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.23f to Color(0xFF2764E7), 0.68f to Color(0xFF5CD1FF), 1f to Color(0xFF6CE0FF), center = Offset(7.0016f, 14.0011f), radius = 13.2098f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.24f to Color(0xFFFFD638), 0.64f to Color(0xFFFAB500), 0.99f to Color(0xFFCA6407), start = Offset(6f, 7f), end = Offset(6f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 18f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1.88f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -0.3f)
                lineTo(8.28f, 7.6f)
                arcTo(2f, 2f, 0f, false, false, 6.88f, 7f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _DocumentFolder20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder20: ImageVector? = null
