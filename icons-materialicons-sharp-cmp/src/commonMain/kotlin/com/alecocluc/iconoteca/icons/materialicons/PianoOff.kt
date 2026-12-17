package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PianoOff: ImageVector
    get() {
        if (_PianoOff != null) {
            return _PianoOff!!
        }
        _PianoOff = ImageVector.Builder(
            name = "PianoOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(3f, 5.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(15.17f)
                lineToRelative(1.61f, 1.61f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(8.25f, 19f)
                horizontalLineTo(5f)
                verticalLineTo(7.83f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(4.67f)
                horizontalLineToRelative(1.25f)
                verticalLineTo(19f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-0.67f)
                lineToRelative(3.25f, 3.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(5.83f, 3f)
                horizontalLineTo(21f)
                verticalLineToRelative(15.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(9.17f)
                lineToRelative(-4f, -4f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.17f)
                lineTo(5.83f, 3f)
                close()
            }
        }.build()
        return _PianoOff!!
    }

@Suppress("ObjectPropertyName")
private var _PianoOff: ImageVector? = null
