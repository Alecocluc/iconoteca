package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Circle12: ImageVector
    get() {
        if (_Circle12 != null) {
            return _Circle12!!
        }
        _Circle12 = ImageVector.Builder(
            name = "Circle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 6f, 1f)
                close()
            }
        }.build()
        return _Circle12!!
    }

@Suppress("ObjectPropertyName")
private var _Circle12: ImageVector? = null
