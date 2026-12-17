package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DownloadSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 112f)
                lineToRelative(-40f, 40f)
                lineTo(88f, 112f)
                close()
            }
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
                moveTo(82.34f, 117.66f)
                arcTo(8f, 8f, 0f, false, true, 88f, 104f)
                horizontalLineToRelative(32f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-40f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(25f, 2.34f)
                lineTo(128f, 140.69f)
                lineTo(148.69f, 120f)
                close()
            }
        }.build()
        return _DownloadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadSimple: ImageVector? = null
