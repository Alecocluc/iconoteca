package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Monster: ImageVector
    get() {
        if (_Monster != null) {
            return _Monster!!
        }
        _Monster = ImageVector.Builder(
            name = "Monster",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineTo(24f)
                horizontalLineTo(5.42f)
                verticalLineTo(12.39f)
                lineTo(12f, 18.19f)
                lineTo(18.58f, 12.39f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                lineTo(12f, 11.23f)
                lineTo(0f, 0f)
                close()
            }
        }.build()
        return _Monster!!
    }

@Suppress("ObjectPropertyName")
private var _Monster: ImageVector? = null
