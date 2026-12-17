package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DownloadSimple: ImageVector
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
                moveTo(222f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-98.24f, 4.24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(134f, 137.51f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(97.51f)
                lineTo(92.24f, 107.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
            }
        }.build()
        return _DownloadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadSimple: ImageVector? = null
