package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dismiss32: ImageVector
    get() {
        if (_Dismiss32 != null) {
            return _Dismiss32!!
        }
        _Dismiss32 = ImageVector.Builder(
            name = "Dismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.29f, 4.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.41f, 1.4f)
                lineTo(17.41f, 16f)
                lineToRelative(10.3f, 10.29f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.41f)
                lineToRelative(-10.3f, -10.29f)
                lineToRelative(-10.28f, 10.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(10.3f, -10.3f)
                lineTo(4.28f, 5.72f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineTo(16f, 14.6f)
                lineToRelative(10.29f, -10.3f)
                close()
            }
        }.build()
        return _Dismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss32: ImageVector? = null
