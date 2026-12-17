package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BookBookmark: ImageVector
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
                moveTo(208f, 20f)
                horizontalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 36f, 56f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(60f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 208f, 20f)
                close()
                moveTo(120f, 44f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(60f)
                lineToRelative(-12.81f, -9.6f)
                arcToRelative(12f, 12f, 0f, false, false, -14.4f, 0f)
                lineTo(120f, 104f)
                close()
                moveToRelative(76f, 128f)
                horizontalLineTo(72f)
                arcToRelative(35.59f, 35.59f, 0f, false, false, -12f, 2.06f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 72f, 44f)
                horizontalLineTo(96f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, 9.6f)
                lineTo(140f, 119f)
                lineToRelative(24.81f, 18.6f)
                arcTo(12f, 12f, 0f, false, false, 184f, 128f)
                verticalLineTo(44f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
