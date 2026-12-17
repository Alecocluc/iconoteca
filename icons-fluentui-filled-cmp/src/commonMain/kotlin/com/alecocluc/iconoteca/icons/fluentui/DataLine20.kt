package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataLine20: ImageVector
    get() {
        if (_DataLine20 != null) {
            return _DataLine20!!
        }
        _DataLine20 = ImageVector.Builder(
            name = "DataLine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.44f, 2.32f)
                lineToRelative(-1.29f, 1.92f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.05f, -1.08f)
                lineTo(6.95f, 14f)
                arcTo(2.51f, 2.51f, 0f, false, true, 4.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2.05f, -3.92f)
                lineTo(9.05f, 12f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 3.4f, -2.83f)
                lineToRelative(1.28f, -1.92f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 5.5f)
                close()
            }
        }.build()
        return _DataLine20!!
    }

@Suppress("ObjectPropertyName")
private var _DataLine20: ImageVector? = null
