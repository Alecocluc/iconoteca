package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark28: ImageVector
    get() {
        if (_Checkmark28 != null) {
            return _Checkmark28!!
        }
        _Checkmark28 = ImageVector.Builder(
            name = "Checkmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.5f, 19.59f)
                lineToRelative(-6.3f, -6.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(7f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(14f, -14f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(10.5f, 19.6f)
                close()
            }
        }.build()
        return _Checkmark28!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark28: ImageVector? = null
