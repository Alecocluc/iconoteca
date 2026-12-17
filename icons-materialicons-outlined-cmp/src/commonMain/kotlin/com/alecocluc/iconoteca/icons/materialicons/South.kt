package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.South: ImageVector
    get() {
        if (_South != null) {
            return _South!!
        }
        _South = ImageVector.Builder(
            name = "South",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 15f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(13f, 18.17f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(16.17f)
                lineToRelative(-4.59f, -4.59f)
                lineTo(5f, 15f)
                lineToRelative(7f, 7f)
                lineToRelative(7f, -7f)
                close()
            }
        }.build()
        return _South!!
    }

@Suppress("ObjectPropertyName")
private var _South: ImageVector? = null
