package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Van: ImageVector
    get() {
        if (_Van != null) {
            return _Van!!
        }
        _Van = ImageVector.Builder(
            name = "Van",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.11f, 112.18f)
                lineTo(207.54f, 59.09f)
                arcTo(19.94f, 19.94f, 0f, false, false, 192.26f, 52f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(46.06f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineToRelative(40.12f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineTo(236f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(120f)
                arcTo(12.05f, 12.05f, 0f, false, false, 253.11f, 112.18f)
                close()
                moveTo(217.89f, 108f)
                horizontalLineTo(176f)
                verticalLineTo(76f)
                horizontalLineToRelative(14.42f)
                close()
                moveTo(104f, 108f)
                verticalLineTo(76f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(32f)
                close()
                moveTo(80f, 76f)
                verticalLineToRelative(32f)
                horizontalLineTo(36f)
                verticalLineTo(76f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 204f)
                close()
                moveToRelative(108f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 204f)
                close()
                moveToRelative(33.94f, -24f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(113.94f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(36f)
                verticalLineTo(132f)
                horizontalLineTo(232f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _Van!!
    }

@Suppress("ObjectPropertyName")
private var _Van: ImageVector? = null
