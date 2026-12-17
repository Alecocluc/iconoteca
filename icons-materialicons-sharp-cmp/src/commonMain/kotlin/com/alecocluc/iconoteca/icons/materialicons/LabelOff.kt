package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LabelOff: ImageVector
    get() {
        if (_LabelOff != null) {
            return _LabelOff!!
        }
        _LabelOff = ImageVector.Builder(
            name = "LabelOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 12f)
                lineToRelative(-4.97f, -7f)
                horizontalLineTo(8.66f)
                lineToRelative(10.7f, 10.73f)
                close()
                moveTo(2f, 4f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(14f)
                lineToRelative(2f, 2f)
                lineToRelative(1.41f, -1.41f)
                lineTo(3.44f, 2.62f)
                close()
            }
        }.build()
        return _LabelOff!!
    }

@Suppress("ObjectPropertyName")
private var _LabelOff: ImageVector? = null
