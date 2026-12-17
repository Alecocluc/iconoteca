package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DownloadSimple: ImageVector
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
                moveTo(228f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(52f)
                horizontalLineTo(204f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-108.49f, 8.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(140f, 123f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(83f)
                lineTo(96.49f, 103.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                close()
            }
        }.build()
        return _DownloadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadSimple: ImageVector? = null
