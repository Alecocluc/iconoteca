package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ThumbsUp: ImageVector
    get() {
        if (_ThumbsUp != null) {
            return _ThumbsUp!!
        }
        _ThumbsUp = ImageVector.Builder(
            name = "ThumbsUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 104f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234f, 80.12f)
                arcTo(24f, 24f, 0f, false, false, 216f, 72f)
                horizontalLineTo(160f)
                verticalLineTo(56f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 4.42f)
                lineTo(75.06f, 96f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(204f)
                arcToRelative(24f, 24f, 0f, false, false, 23.82f, -21f)
                lineToRelative(12f, -96f)
                arcTo(24f, 24f, 0f, false, false, 234f, 80.12f)
                close()
                moveTo(32f, 112f)
                horizontalLineTo(72f)
                verticalLineToRelative(88f)
                horizontalLineTo(32f)
                close()
                moveTo(223.94f, 97f)
                lineToRelative(-12f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -7.94f, 7f)
                horizontalLineTo(88f)
                verticalLineTo(105.89f)
                lineToRelative(36.71f, -73.43f)
                arcTo(24f, 24f, 0f, false, true, 144f, 56f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 7.94f, 9f)
                close()
            }
        }.build()
        return _ThumbsUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUp: ImageVector? = null
