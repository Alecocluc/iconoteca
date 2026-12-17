package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.North: ImageVector
    get() {
        if (_North != null) {
            return _North!!
        }
        _North = ImageVector.Builder(
            name = "North",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5f, 9f)
                lineToRelative(1.41f, 1.41f)
                lineTo(11f, 5.83f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineTo(5.83f)
                lineToRelative(4.59f, 4.59f)
                lineTo(19f, 9f)
                lineToRelative(-7f, -7f)
                lineToRelative(-7f, 7f)
                close()
            }
        }.build()
        return _North!!
    }

@Suppress("ObjectPropertyName")
private var _North: ImageVector? = null
