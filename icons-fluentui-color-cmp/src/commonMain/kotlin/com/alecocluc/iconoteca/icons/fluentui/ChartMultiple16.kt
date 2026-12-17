package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChartMultiple16: ImageVector
    get() {
        if (_ChartMultiple16 != null) {
            return _ChartMultiple16!!
        }
        _ChartMultiple16 = ImageVector.Builder(
            name = "ChartMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(11.99f, 14.76f), end = Offset(-1.28f, 1.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.46f, 2.1f)
                curveToRelative(0.29f, -0.06f, 0.54f, 0.18f, 0.54f, 0.47f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.43f)
                curveToRelative(0.3f, 0f, 0.53f, 0.25f, 0.47f, 0.54f)
                arcTo(5.5f, 5.5f, 0f, true, true, 5.46f, 2.1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.75f to Color(0x0030116E), center = Offset(8.34f, 13f), radius = 2.7488f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(5.46f, 2.1f)
                curveToRelative(0.29f, -0.06f, 0.54f, 0.18f, 0.54f, 0.47f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.43f)
                curveToRelative(0.3f, 0f, 0.53f, 0.25f, 0.47f, 0.54f)
                arcTo(5.5f, 5.5f, 0f, true, true, 5.46f, 2.1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 1f to Color(0x0030116E), center = Offset(11.1f, 11.63f), radius = 2.7488f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(5.46f, 2.1f)
                curveToRelative(0.29f, -0.06f, 0.54f, 0.18f, 0.54f, 0.47f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.43f)
                curveToRelative(0.3f, 0f, 0.53f, 0.25f, 0.47f, 0.54f)
                arcTo(5.5f, 5.5f, 0f, true, true, 5.46f, 2.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(13.25f, 5.15f), end = Offset(12.98f, 0.03f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 6.57f)
                curveTo(13f, 3.49f, 10.5f, 1f, 7.43f, 1f)
                curveToRelative(-0.24f, 0f, -0.43f, 0.2f, -0.43f, 0.45f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.24f, 0f, 0.44f, -0.19f, 0.44f, -0.43f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(14.74f, 3.24f), end = Offset(20.32f, 5.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(10.5f, 8.5f), end = Offset(14.47f, 10.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(7.5f, 10f), end = Offset(10.01f, 11.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ChartMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple16: ImageVector? = null
