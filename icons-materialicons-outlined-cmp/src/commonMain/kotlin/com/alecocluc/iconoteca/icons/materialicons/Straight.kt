package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Straight: ImageVector
    get() {
        if (_Straight != null) {
            return _Straight!!
        }
        _Straight = ImageVector.Builder(
            name = "Straight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6.83f)
                lineTo(9.41f, 8.41f)
                lineTo(8f, 7f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(13f, 6.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Straight!!
    }

@Suppress("ObjectPropertyName")
private var _Straight: ImageVector? = null
