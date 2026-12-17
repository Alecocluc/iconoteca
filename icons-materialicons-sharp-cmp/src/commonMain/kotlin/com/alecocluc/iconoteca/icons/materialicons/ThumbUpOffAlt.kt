package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ThumbUpOffAlt: ImageVector
    get() {
        if (_ThumbUpOffAlt != null) {
            return _ThumbUpOffAlt!!
        }
        _ThumbUpOffAlt = ImageVector.Builder(
            name = "ThumbUpOffAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.17f, 1f)
                lineTo(7f, 8.18f)
                verticalLineTo(21f)
                horizontalLineToRelative(12.31f)
                lineTo(23f, 12.4f)
                verticalLineTo(8f)
                horizontalLineToRelative(-8.31f)
                lineToRelative(1.12f, -5.38f)
                lineTo(14.17f, 1f)
                close()
                moveTo(1f, 9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineTo(1f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _ThumbUpOffAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUpOffAlt: ImageVector? = null
