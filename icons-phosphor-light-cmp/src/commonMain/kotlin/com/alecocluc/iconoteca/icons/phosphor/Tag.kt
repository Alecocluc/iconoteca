package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tag: ImageVector
    get() {
        if (_Tag != null) {
            return _Tag!!
        }
        _Tag = ImageVector.Builder(
            name = "Tag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.91f, 137.42f)
                lineTo(142.59f, 38.1f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 4.1f, 9.9f)
                lineToRelative(99.32f, 99.32f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(84.69f, -84.69f)
                arcTo(14f, 14f, 0f, false, false, 241.91f, 137.42f)
                close()
                moveToRelative(-8.49f, 11.31f)
                lineToRelative(-84.69f, 84.69f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(46.59f, 134.1f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, -1.41f)
                verticalLineTo(46f)
                horizontalLineToRelative(86.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(99.32f, 99.31f)
                arcTo(2f, 2f, 0f, false, true, 233.42f, 148.73f)
                close()
                moveTo(94f, 84f)
                arcTo(10f, 10f, 0f, true, true, 84f, 74f)
                arcTo(10f, 10f, 0f, false, true, 94f, 84f)
                close()
            }
        }.build()
        return _Tag!!
    }

@Suppress("ObjectPropertyName")
private var _Tag: ImageVector? = null
