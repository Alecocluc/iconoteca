package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Peertube: ImageVector
    get() {
        if (_Peertube != null) {
            return _Peertube!!
        }
        _Peertube = ImageVector.Builder(
            name = "Peertube",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.545f)
                verticalLineToRelative(10.91f)
                lineTo(20.727f, 12f)
                moveTo(3.273f, 12f)
                verticalLineToRelative(12f)
                lineTo(12f, 17.455f)
                moveTo(3.273f, 0f)
                verticalLineToRelative(12f)
                lineTo(12f, 6.545f)
            }
        }.build()
        return _Peertube!!
    }

@Suppress("ObjectPropertyName")
private var _Peertube: ImageVector? = null
