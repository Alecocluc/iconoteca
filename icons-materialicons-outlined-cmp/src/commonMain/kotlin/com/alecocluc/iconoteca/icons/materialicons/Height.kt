package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Height: ImageVector
    get() {
        if (_Height != null) {
            return _Height!!
        }
        _Height = ImageVector.Builder(
            name = "Height",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.99f)
                horizontalLineToRelative(3f)
                lineTo(12f, 3f)
                lineTo(8f, 6.99f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(10.02f)
                horizontalLineTo(8f)
                lineTo(12f, 21f)
                lineToRelative(4f, -3.99f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Height!!
    }

@Suppress("ObjectPropertyName")
private var _Height: ImageVector? = null
