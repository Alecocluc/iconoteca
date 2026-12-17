package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Connected16: ImageVector
    get() {
        if (_Connected16 != null) {
            return _Connected16!!
        }
        _Connected16 = ImageVector.Builder(
            name = "Connected16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.02f, 4.72f)
                arcToRelative(2f, 2f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.26f, 2.26f)
                arcToRelative(2f, 2f, 0f, false, true, 2.04f, 0f)
                lineToRelative(2.26f, -2.26f)
                arcToRelative(2f, 2f, 0f, true, true, 0.7f, 0.7f)
                lineTo(9.72f, 6.98f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.04f)
                lineToRelative(2.26f, 2.26f)
                arcToRelative(2f, 2f, 0f, true, true, -0.7f, 0.7f)
                lineTo(9.02f, 9.72f)
                arcToRelative(2f, 2f, 0f, false, true, -2.04f, 0f)
                lineToRelative(-2.26f, 2.26f)
                arcToRelative(2f, 2f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2.26f, -2.26f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.04f)
                lineTo(4.02f, 4.72f)
                close()
            }
        }.build()
        return _Connected16!!
    }

@Suppress("ObjectPropertyName")
private var _Connected16: ImageVector? = null
