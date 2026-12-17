package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Prohibited28: ImageVector
    get() {
        if (_Prohibited28 != null) {
            return _Prohibited28!!
        }
        _Prohibited28 = ImageVector.Builder(
            name = "Prohibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.33f, 6.26f)
                arcTo(10f, 10f, 0f, false, false, 6.26f, 20.33f)
                lineTo(20.33f, 6.26f)
                close()
                moveToRelative(1.41f, 1.41f)
                lineTo(7.67f, 21.74f)
                arcTo(10f, 10f, 0f, false, false, 21.74f, 7.67f)
                close()
                moveTo(5.51f, 5.51f)
                arcTo(12f, 12f, 0f, true, true, 22.5f, 22.5f)
                arcTo(12f, 12f, 0f, false, true, 5.5f, 5.5f)
                close()
            }
        }.build()
        return _Prohibited28!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited28: ImageVector? = null
