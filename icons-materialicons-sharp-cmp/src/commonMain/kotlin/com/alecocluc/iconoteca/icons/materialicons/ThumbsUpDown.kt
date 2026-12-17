package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ThumbsUpDown: ImageVector
    get() {
        if (_ThumbsUpDown != null) {
            return _ThumbsUpDown!!
        }
        _ThumbsUpDown = ImageVector.Builder(
            name = "ThumbsUpDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                horizontalLineTo(5.82f)
                lineToRelative(0.78f, -3.78f)
                lineTo(5.38f, 0f)
                lineTo(0f, 5.38f)
                verticalLineTo(14f)
                horizontalLineToRelative(9.24f)
                lineTo(12f, 7.54f)
                close()
                moveToRelative(2.76f, 5f)
                lineTo(12f, 16.46f)
                verticalLineTo(19f)
                horizontalLineToRelative(6.18f)
                lineToRelative(-0.78f, 3.78f)
                lineTo(18.62f, 24f)
                lineTo(24f, 18.62f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _ThumbsUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUpDown: ImageVector? = null
