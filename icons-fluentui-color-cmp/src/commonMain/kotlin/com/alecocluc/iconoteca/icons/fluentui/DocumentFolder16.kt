package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentFolder16: ImageVector
    get() {
        if (_DocumentFolder16 != null) {
            return _DocumentFolder16!!
        }
        _DocumentFolder16 = ImageVector.Builder(
            name = "DocumentFolder16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 1f to Color(0xFF9C6CFE), start = Offset(14.2f, 13.54f), end = Offset(15.25f, 5.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 5.5f)
                curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.34f to Color(0x005750E2), 1f to Color(0xFF5750E2), start = Offset(13f, 6.77f), end = Offset(11f, 6.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 5.5f)
                curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.23f to Color(0xFF2764E7), 0.68f to Color(0xFF5CD1FF), 1f to Color(0xFF6CE0FF), center = Offset(5.4f, 10f), radius = 9.2638f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 3.5f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.24f to Color(0xFFFFD638), 0.64f to Color(0xFFFAB500), 0.99f to Color(0xFFCA6407), start = Offset(4.57f, 5f), end = Offset(4.57f, 17.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 5f)
                curveTo(2.67f, 5f, 2f, 5.67f, 2f, 6.5f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineTo(6.15f, 5.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.09f, 5f)
                horizontalLineTo(3.5f)
                close()
            }
        }.build()
        return _DocumentFolder16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder16: ImageVector? = null
