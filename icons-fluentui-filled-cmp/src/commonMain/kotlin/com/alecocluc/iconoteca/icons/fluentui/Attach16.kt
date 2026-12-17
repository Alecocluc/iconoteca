package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach16: ImageVector
    get() {
        if (_Attach16 != null) {
            return _Attach16!!
        }
        _Attach16 = ImageVector.Builder(
            name = "Attach16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 1.75f)
                curveToRelative(-1f, 0f, -1.94f, 0.39f, -2.65f, 1.1f)
                lineToRelative(-4.6f, 4.6f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3.31f, 8.5f)
                lineToRelative(4.6f, -4.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.18f, 3.18f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(5.3f, -5.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 3.18f, 3.18f)
                lineToRelative(5.3f, -5.3f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.65f, -6.4f)
                close()
            }
        }.build()
        return _Attach16!!
    }

@Suppress("ObjectPropertyName")
private var _Attach16: ImageVector? = null
