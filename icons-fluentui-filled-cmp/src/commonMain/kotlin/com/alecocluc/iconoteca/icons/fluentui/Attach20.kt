package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach20: ImageVector
    get() {
        if (_Attach20 != null) {
            return _Attach20!!
        }
        _Attach20 = ImageVector.Builder(
            name = "Attach20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.28f, 10.6f)
                lineToRelative(5.3f, -5.3f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.9f, 3.9f)
                lineTo(8.1f, 15.55f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.77f, -1.77f)
                lineTo(12f, 8.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-5.66f, 5.66f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.89f, 3.89f)
                lineToRelative(6.36f, -6.36f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -6f, -6.02f)
                lineToRelative(-5.31f, 5.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.07f)
                close()
            }
        }.build()
        return _Attach20!!
    }

@Suppress("ObjectPropertyName")
private var _Attach20: ImageVector? = null
