package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle48: ImageVector
    get() {
        if (_Triangle48 != null) {
            return _Triangle48!!
        }
        _Triangle48 = ImageVector.Builder(
            name = "Triangle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.47f, 7.23f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 7.5f, 0.04f)
                lineToRelative(15.53f, 29.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 39.74f, 43f)
                horizontalLineTo(8.26f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.74f, -6.27f)
                lineToRelative(15.95f, -29.5f)
                close()
            }
        }.build()
        return _Triangle48!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle48: ImageVector? = null
