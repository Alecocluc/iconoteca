package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ThumbDownAlt: ImageVector
    get() {
        if (_ThumbDownAlt != null) {
            return _ThumbDownAlt!!
        }
        _ThumbDownAlt = ImageVector.Builder(
            name = "ThumbDownAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 11.6f)
                verticalLineTo(16f)
                horizontalLineToRelative(8.31f)
                lineToRelative(-1.12f, 5.38f)
                lineTo(9.83f, 23f)
                lineTo(17f, 15.82f)
                verticalLineTo(3f)
                horizontalLineTo(4.69f)
                close()
                moveTo(19f, 3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ThumbDownAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDownAlt: ImageVector? = null
