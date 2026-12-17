package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Line48: ImageVector
    get() {
        if (_Line48 != null) {
            return _Line48!!
        }
        _Line48 = ImageVector.Builder(
            name = "Line48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.56f, 4.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-37f, 37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(37f, -37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
            }
        }.build()
        return _Line48!!
    }

@Suppress("ObjectPropertyName")
private var _Line48: ImageVector? = null
