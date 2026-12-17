package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Prohibited24: ImageVector
    get() {
        if (_Prohibited24 != null) {
            return _Prohibited24!!
        }
        _Prohibited24 = ImageVector.Builder(
            name = "Prohibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.9f, 5.68f)
                arcTo(8f, 8f, 0f, false, false, 5.69f, 16.91f)
                lineTo(16.91f, 5.68f)
                close()
                moveToRelative(1.42f, 1.41f)
                lineTo(7.09f, 18.32f)
                arcTo(8f, 8f, 0f, false, false, 18.32f, 7.09f)
                close()
                moveTo(4.92f, 4.93f)
                arcToRelative(10f, 10f, 0f, true, true, 14.15f, 14.14f)
                arcTo(10f, 10f, 0f, false, true, 4.93f, 4.93f)
                close()
            }
        }.build()
        return _Prohibited24!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited24: ImageVector? = null
