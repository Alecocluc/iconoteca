package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ThumbsDown: ImageVector
    get() {
        if (_ThumbsDown != null) {
            return _ThumbsDown!!
        }
        _ThumbsDown = ImageVector.Builder(
            name = "ThumbsDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 48f)
                verticalLineTo(152f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.82f, 157f)
                lineToRelative(-12f, -96f)
                arcTo(24f, 24f, 0f, false, false, 204f, 40f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(75.06f)
                lineToRelative(37.78f, 75.58f)
                arcTo(8f, 8f, 0f, false, false, 120f, 240f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineTo(184f)
                horizontalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, false, 23.82f, -27f)
                close()
                moveTo(72f, 144f)
                horizontalLineTo(32f)
                verticalLineTo(56f)
                horizontalLineTo(72f)
                close()
                moveToRelative(150f, 21.29f)
                arcToRelative(7.88f, 7.88f, 0f, false, true, -6f, 2.71f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                arcToRelative(24f, 24f, 0f, false, true, -19.29f, 23.54f)
                lineTo(88f, 150.11f)
                verticalLineTo(56f)
                horizontalLineTo(204f)
                arcToRelative(8f, 8f, 0f, false, true, 7.94f, 7f)
                lineToRelative(12f, 96f)
                arcTo(7.87f, 7.87f, 0f, false, true, 222f, 165.29f)
                close()
            }
        }.build()
        return _ThumbsDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsDown: ImageVector? = null
