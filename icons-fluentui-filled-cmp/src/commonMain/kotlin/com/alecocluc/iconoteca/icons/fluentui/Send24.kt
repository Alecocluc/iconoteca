package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Send24: ImageVector
    get() {
        if (_Send24 != null) {
            return _Send24!!
        }
        _Send24 = ImageVector.Builder(
            name = "Send24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.81f, 12.2f)
                lineToRelative(-7.53f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.32f)
                lineToRelative(-2.6f, 6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 0.94f)
                lineToRelative(18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.94f)
                lineToRelative(2.6f, 6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.32f)
                lineToRelative(7.53f, 1.25f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.4f)
                close()
            }
        }.build()
        return _Send24!!
    }

@Suppress("ObjectPropertyName")
private var _Send24: ImageVector? = null
