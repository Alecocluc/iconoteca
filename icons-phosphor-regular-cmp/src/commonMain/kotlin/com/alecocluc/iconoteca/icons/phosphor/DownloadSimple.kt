package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.DownloadSimple: ImageVector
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
                moveTo(224f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(56f)
                horizontalLineTo(208f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-101.66f, 5.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(136f, 132.69f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(92.69f)
                lineTo(93.66f, 106.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                close()
            }
        }.build()
        return _DownloadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadSimple: ImageVector? = null
