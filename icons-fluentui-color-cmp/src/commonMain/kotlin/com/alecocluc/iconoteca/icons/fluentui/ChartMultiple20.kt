package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChartMultiple20: ImageVector
    get() {
        if (_ChartMultiple20 != null) {
            return _ChartMultiple20!!
        }
        _ChartMultiple20 = ImageVector.Builder(
            name = "ChartMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(15.07f, 17.93f), end = Offset(0.5f, 3.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 4.02f)
                curveToRelative(0.28f, -0.02f, 0.5f, 0.2f, 0.5f, 0.48f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.48f, 0.5f)
                arcTo(6f, 6f, 0f, true, true, 8.5f, 4.02f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.75f to Color(0x0030116E), center = Offset(11f, 16f), radius = 3f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(8.5f, 4.02f)
                curveToRelative(0.28f, -0.02f, 0.5f, 0.2f, 0.5f, 0.48f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.48f, 0.5f)
                arcTo(6f, 6f, 0f, true, true, 8.5f, 4.02f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 1f to Color(0x0030116E), center = Offset(14f, 14.5f), radius = 3f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(8.5f, 4.02f)
                curveToRelative(0.28f, -0.02f, 0.5f, 0.2f, 0.5f, 0.48f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.48f, 0.5f)
                arcTo(6f, 6f, 0f, true, true, 8.5f, 4.02f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(17.29f, 6.84f), end = Offset(16.98f, 0.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.52f, 9f)
                curveToRelative(0.26f, 0f, 0.48f, -0.2f, 0.48f, -0.46f)
                verticalLineTo(8.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10.46f, 2f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.46f, 0.48f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6.02f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(17.74f, 7.24f), end = Offset(23.32f, 9.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(13.5f, 12.5f), end = Offset(17.47f, 14.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(10.5f, 14f), end = Offset(13.01f, 15.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ChartMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple20: ImageVector? = null
