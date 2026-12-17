package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FilterAltOff: ImageVector
    get() {
        if (_FilterAltOff != null) {
            return _FilterAltOff!!
        }
        _FilterAltOff = ImageVector.Builder(
            name = "FilterAltOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.05f, 4f)
                horizontalLineTo(6.83f)
                lineToRelative(7.97f, 7.97f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(10f, 13f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3.17f)
                lineToRelative(5.78f, 5.78f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _FilterAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAltOff: ImageVector? = null
