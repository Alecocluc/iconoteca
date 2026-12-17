package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandSwipeRight: ImageVector
    get() {
        if (_HandSwipeRight != null) {
            return _HandSwipeRight!!
        }
        _HandSwipeRight = ImageVector.Builder(
            name = "HandSwipeRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 140f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 24.66f, -8.08f, 41.1f, -8.42f, 41.79f)
                arcToRelative(4f, 4f, 0f, true, true, -7.16f, -3.58f)
                curveToRelative(0.07f, -0.15f, 7.58f, -15.55f, 7.58f, -38.21f)
                verticalLineTo(140f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(124f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(68f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -7.39f, 2.11f)
                lineToRelative(-18.68f, -30f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.12f)
                arcToRelative(16f, 16f, 0f, false, false, -27.72f, 16f)
                lineToRelative(29.31f, 50f)
                arcToRelative(4f, 4f, 0f, false, true, -6.9f, 4f)
                lineTo(23.22f, 168f)
                arcToRelative(24f, 24f, 0f, false, true, 41.52f, -24.09f)
                lineTo(76f, 162f)
                verticalLineTo(68f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(38.13f)
                arcToRelative(24f, 24f, 0f, false, true, 39.94f, 16.06f)
                arcTo(24f, 24f, 0f, false, true, 204f, 140f)
                close()
                moveToRelative(38.83f, -86.83f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(230.34f, 52f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(62.34f)
                lineTo(205.17f, 85.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(4f, 4f, 0f, false, false, 242.83f, 53.17f)
                close()
            }
        }.build()
        return _HandSwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeRight: ImageVector? = null
