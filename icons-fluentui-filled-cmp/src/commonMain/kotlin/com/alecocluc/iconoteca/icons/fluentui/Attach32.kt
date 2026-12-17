package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach32: ImageVector
    get() {
        if (_Attach32 != null) {
            return _Attach32!!
        }
        _Attach32 = ImageVector.Builder(
            name = "Attach32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.03f, 4.4f)
                arcTo(8.18f, 8.18f, 0f, true, true, 27.6f, 15.97f)
                lineTo(15.06f, 28.52f)
                arcToRelative(5.06f, 5.06f, 0f, true, true, -7.16f, -7.17f)
                lineToRelative(11.14f, -11.14f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.77f, 1.77f)
                lineTo(9.67f, 23.12f)
                arcToRelative(2.56f, 2.56f, 0f, false, false, 3.62f, 3.63f)
                lineTo(25.84f, 14.2f)
                arcToRelative(5.68f, 5.68f, 0f, true, false, -8.04f, -8.03f)
                lineTo(4.13f, 19.83f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.77f)
                lineTo(16.03f, 4.4f)
                close()
            }
        }.build()
        return _Attach32!!
    }

@Suppress("ObjectPropertyName")
private var _Attach32: ImageVector? = null
