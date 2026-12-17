package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BookBookmark: ImageVector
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
                moveToRelative(-24f, 96f)
                lineToRelative(-25.61f, -19.2f)
                arcToRelative(4f, 4f, 0f, false, false, -4.8f, 0f)
                lineTo(128f, 120f)
                verticalLineTo(40f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
