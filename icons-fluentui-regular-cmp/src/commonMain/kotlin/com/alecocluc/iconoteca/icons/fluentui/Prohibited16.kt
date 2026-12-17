package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited16: ImageVector
    get() {
        if (_Prohibited16 != null) {
            return _Prohibited16!!
        }
        _Prohibited16 = ImageVector.Builder(
            name = "Prohibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.87f, 3.42f)
                arcToRelative(6f, 6f, 0f, false, false, -8.45f, 8.45f)
                lineToRelative(8.45f, -8.45f)
                close()
                moveToRelative(0.71f, 0.7f)
                lineToRelative(-8.45f, 8.46f)
                arcToRelative(6f, 6f, 0f, false, false, 8.45f, -8.45f)
                close()
                moveTo(3.05f, 3.06f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, true, -9.9f, -9.9f)
                close()
            }
        }.build()
        return _Prohibited16!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited16: ImageVector? = null
