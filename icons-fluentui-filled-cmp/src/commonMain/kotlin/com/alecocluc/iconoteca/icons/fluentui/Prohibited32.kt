package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Prohibited32: ImageVector
    get() {
        if (_Prohibited32 != null) {
            return _Prohibited32!!
        }
        _Prohibited32 = ImageVector.Builder(
            name = "Prohibited32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.03f, 23.2f)
                arcTo(11.5f, 11.5f, 0f, false, true, 23.2f, 7.03f)
                lineTo(7.03f, 23.2f)
                close()
                moveToRelative(1.77f, 1.77f)
                lineTo(24.97f, 8.8f)
                arcTo(11.5f, 11.5f, 0f, false, true, 8.8f, 24.97f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, false, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, -28f, 0f)
                close()
            }
        }.build()
        return _Prohibited32!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited32: ImageVector? = null
