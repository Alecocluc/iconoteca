package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BookBookmark: ImageVector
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
            ) {
                moveTo(208f, 26f)
                horizontalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 42f, 56f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(54f)
                verticalLineToRelative(-2f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 208f, 26f)
                close()
                moveTo(118f, 38f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(78f)
                lineTo(147.59f, 99.2f)
                arcToRelative(6f, 6f, 0f, false, false, -7.2f, 0f)
                lineTo(118f, 116f)
                close()
                moveToRelative(84f, 148f)
                horizontalLineTo(72f)
                arcToRelative(29.87f, 29.87f, 0f, false, false, -18f, 6f)
                verticalLineTo(56f)
                arcTo(18f, 18f, 0f, false, true, 72f, 38f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, 4.8f)
                lineTo(144f, 111.5f)
                lineToRelative(28.41f, 21.3f)
                arcTo(6f, 6f, 0f, false, false, 182f, 128f)
                verticalLineTo(38f)
                horizontalLineToRelative(20f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
