package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AppStoreLogo: ImageVector
    get() {
        if (_AppStoreLogo != null) {
            return _AppStoreLogo!!
        }
        _AppStoreLogo = ImageVector.Builder(
            name = "AppStoreLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(83.66f, 180.12f)
                lineToRelative(-4.8f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, -13.72f, -8.24f)
                lineToRelative(4.8f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 13.72f, 8.24f)
                close()
                moveTo(128f, 152f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(91.47f)
                lineToRelative(27.2f, -45.33f)
                lineTo(105.14f, 68.12f)
                arcToRelative(8f, 8f, 0f, false, true, 13.72f, -8.24f)
                lineTo(128f, 75.12f)
                lineToRelative(9.14f, -15.24f)
                arcToRelative(8f, 8f, 0f, false, true, 13.72f, 8.24f)
                lineTo(110.13f, 136f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(72f, 0f)
                horizontalLineTo(174.13f)
                lineToRelative(16.73f, 27.88f)
                arcToRelative(8f, 8f, 0f, false, true, -13.72f, 8.24f)
                lineToRelative(-38.4f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 13.72f, -8.24f)
                lineTo(164.53f, 136f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _AppStoreLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppStoreLogo: ImageVector? = null
