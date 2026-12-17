package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Spinner: ImageVector
    get() {
        if (_Spinner != null) {
            return _Spinner!!
        }
        _Spinner = ImageVector.Builder(
            name = "Spinner",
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
                moveToRelative(33.94f, 58.75f)
                lineToRelative(17f, -17f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-17f, 17f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.31f)
                close()
                moveTo(48f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(46.06f, 37.25f)
                lineToRelative(-17f, 17f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(17f, -17f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 11.31f)
                close()
                moveToRelative(0f, -79.19f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                lineToRelative(-17f, -17f)
                arcTo(8f, 8f, 0f, false, true, 77.09f, 65.77f)
                lineToRelative(17f, 17f)
                arcTo(8f, 8f, 0f, false, true, 94.06f, 94.06f)
                close()
                moveTo(136f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(0f, -136f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(54.23f, 118.23f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-17f, -17f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, -11.31f)
                lineToRelative(17f, 17f)
                arcTo(8f, 8f, 0f, false, true, 190.23f, 190.23f)
                close()
                moveTo(208f, 136f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _Spinner!!
    }

@Suppress("ObjectPropertyName")
private var _Spinner: ImageVector? = null
