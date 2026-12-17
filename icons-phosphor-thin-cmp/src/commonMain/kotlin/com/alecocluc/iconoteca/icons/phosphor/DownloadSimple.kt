package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DownloadSimple: ImageVector
    get() {
        if (_DownloadSimple != null) {
            return _DownloadSimple!!
        }
        _DownloadSimple = ImageVector.Builder(
            name = "DownloadSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-94.83f, 2.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(132f, 142.34f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(142.34f)
                lineTo(90.83f, 109.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
            }
        }.build()
        return _DownloadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadSimple: ImageVector? = null
