package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.11f, 8f)
                lineToRelative(1.16f, -2f)
                curveToRelative(0.77f, -1.33f, -0.19f, -3f, -1.73f, -3f)
                horizontalLineTo(4.47f)
                curveToRelative(-1.54f, 0f, -2.5f, 1.67f, -1.73f, 3f)
                lineTo(3.9f, 8f)
                horizontalLineToRelative(16.21f)
                close()
                moveTo(7.95f, 15f)
                lineToRelative(2.32f, 4.01f)
                curveToRelative(0.77f, 1.33f, 2.69f, 1.33f, 3.46f, 0f)
                lineTo(16.05f, 15f)
                horizontalLineToRelative(-8.1f)
                close()
                moveToRelative(11f, -5f)
                horizontalLineTo(5.05f)
                lineToRelative(1.74f, 3f)
                horizontalLineToRelative(10.42f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
