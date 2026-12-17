package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BorderColor: ImageVector
    get() {
        if (_BorderColor != null) {
            return _BorderColor!!
        }
        _BorderColor = ImageVector.Builder(
            name = "BorderColor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 24f)
                horizontalLineTo(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                close()
                moveTo(13.06f, 5.19f)
                lineToRelative(3.75f, 3.75f)
                lineTo(7.75f, 18f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.75f)
                lineToRelative(9.06f, -9.06f)
                close()
                moveToRelative(4.82f, 2.68f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(2.53f, -2.54f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(-2.53f, 2.54f)
                close()
            }
        }.build()
        return _BorderColor!!
    }

@Suppress("ObjectPropertyName")
private var _BorderColor: ImageVector? = null
