package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BookBookmark: ImageVector
    get() {
        if (_BookBookmark != null) {
            return _BookBookmark!!
        }
        _BookBookmark = ImageVector.Builder(
            name = "BookBookmark",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 32f)
                verticalLineTo(192f)
                horizontalLineTo(72f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineTo(56f)
                arcTo(24f, 24f, 0f, false, true, 72f, 32f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(96f)
                lineToRelative(32f, -24f)
                lineToRelative(32f, 24f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 24f)
                horizontalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 40f, 56f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 208f, 24f)
                close()
                moveTo(120f, 40f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(72f)
                lineTo(148.79f, 97.6f)
                arcToRelative(8f, 8f, 0f, false, false, -9.6f, 0f)
                lineTo(120f, 112f)
                close()
                moveToRelative(80f, 144f)
                horizontalLineTo(72f)
                arcToRelative(31.82f, 31.82f, 0f, false, false, -16f, 4.29f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 72f, 40f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, 6.4f)
                lineTo(144f, 114f)
                lineToRelative(27.21f, 20.4f)
                arcTo(8f, 8f, 0f, false, false, 176f, 136f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 3.58f, -0.84f)
                arcTo(8f, 8f, 0f, false, false, 184f, 128f)
                verticalLineTo(40f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
