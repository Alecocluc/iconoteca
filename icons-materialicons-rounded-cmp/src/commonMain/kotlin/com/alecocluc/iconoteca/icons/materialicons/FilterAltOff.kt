package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FilterAltOff: ImageVector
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
                moveTo(19.79f, 5.61f)
                arcTo(0.998f, 0.998f, 0f, false, false, 19f, 4f)
                horizontalLineTo(6.83f)
                lineToRelative(7.97f, 7.97f)
                lineToRelative(4.99f, -6.36f)
                close()
                moveToRelative(0.7f, 14.88f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineTo(10f, 13f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-1.17f)
                lineToRelative(5.07f, 5.07f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                reflectiveCurveToRelative(0.4f, -1.02f, 0.01f, -1.41f)
                close()
            }
        }.build()
        return _FilterAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAltOff: ImageVector? = null
