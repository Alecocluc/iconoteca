package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Miro: ImageVector
    get() {
        if (_Miro != null) {
            return _Miro!!
        }
        _Miro = ImageVector.Builder(
            name = "Miro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.392f, 0f)
                horizontalLineTo(13.9f)
                lineTo(17f, 4.808f)
                lineTo(10.444f, 0f)
                horizontalLineTo(6.949f)
                lineToRelative(3.102f, 6.3f)
                lineTo(3.494f, 0f)
                horizontalLineTo(0f)
                lineToRelative(3.05f, 8.131f)
                lineTo(0f, 24f)
                horizontalLineToRelative(3.494f)
                lineTo(10.05f, 6.985f)
                lineTo(6.949f, 24f)
                horizontalLineToRelative(3.494f)
                lineTo(17f, 5.494f)
                lineTo(13.899f, 24f)
                horizontalLineToRelative(3.493f)
                lineTo(24f, 3.672f)
                lineTo(17.392f, 0f)
                close()
            }
        }.build()
        return _Miro!!
    }

@Suppress("ObjectPropertyName")
private var _Miro: ImageVector? = null
