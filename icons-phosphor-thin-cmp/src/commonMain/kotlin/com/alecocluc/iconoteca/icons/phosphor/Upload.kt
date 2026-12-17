package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(12f, 12f, 0f, false, true, 236f, 136f)
                close()
                moveTo(82.83f, 74.83f)
                lineTo(124f, 33.66f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(33.66f)
                lineToRelative(41.17f, 41.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                close()
                moveTo(196f, 168f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 196f, 168f)
                close()
            }
        }.build()
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
