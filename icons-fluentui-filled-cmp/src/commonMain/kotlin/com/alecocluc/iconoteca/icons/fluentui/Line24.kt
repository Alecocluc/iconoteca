package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Line24: ImageVector
    get() {
        if (_Line24 != null) {
            return _Line24!!
        }
        _Line24 = ImageVector.Builder(
            name = "Line24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-18f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(18f, -18f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _Line24!!
    }

@Suppress("ObjectPropertyName")
private var _Line24: ImageVector? = null
