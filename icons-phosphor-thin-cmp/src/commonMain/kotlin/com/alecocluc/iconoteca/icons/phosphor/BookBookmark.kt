package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BookBookmark: ImageVector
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
                moveTo(208f, 28f)
                horizontalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 44f, 56f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(52f)
                verticalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-92f, 8f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(84f)
                lineToRelative(-25.61f, -19.2f)
                arcToRelative(4f, 4f, 0f, false, false, -4.8f, 0f)
                lineTo(116f, 120f)
                close()
                moveToRelative(88f, 152f)
                horizontalLineTo(72f)
                arcToRelative(27.94f, 27.94f, 0f, false, false, -20f, 8.42f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 72f, 36f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 3.2f)
                lineTo(144f, 109f)
                lineToRelative(29.61f, 22.2f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, 0.8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(36f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
