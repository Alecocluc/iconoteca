package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataLine32: ImageVector
    get() {
        if (_DataLine32 != null) {
            return _DataLine32!!
        }
        _DataLine32 = ImageVector.Builder(
            name = "DataLine32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 9f)
                arcToRelative(4f, 4f, 0f, true, true, 3.08f, 3.9f)
                lineToRelative(-2.37f, 3.16f)
                arcTo(3.99f, 3.99f, 0f, false, true, 19f, 23f)
                arcToRelative(4f, 4f, 0f, false, true, -3.36f, -1.83f)
                lineTo(11f, 22.72f)
                lineTo(11f, 23f)
                arcToRelative(4f, 4f, 0f, true, true, -0.64f, -2.17f)
                lineTo(15f, 19.28f)
                lineTo(15f, 19f)
                arcToRelative(4f, 4f, 0f, false, true, 4.92f, -3.9f)
                lineToRelative(2.37f, -3.16f)
                arcTo(3.99f, 3.99f, 0f, false, true, 21f, 9f)
                close()
                moveToRelative(4f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-8f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
                moveTo(5f, 23f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _DataLine32!!
    }

@Suppress("ObjectPropertyName")
private var _DataLine32: ImageVector? = null
