package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronUp16: ImageVector
    get() {
        if (_ChevronUp16 != null) {
            return _ChevronUp16!!
        }
        _ChevronUp16 = ImageVector.Builder(
            name = "ChevronUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.2f, 10.26f)
                curveToRelative(0.28f, 0.3f, 0.76f, 0.32f, 1.06f, 0.04f)
                lineTo(8f, 6.77f)
                lineToRelative(3.74f, 3.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.02f, -1.1f)
                lineToRelative(-4.25f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.02f, 0f)
                lineToRelative(-4.25f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.04f, 1.06f)
                close()
            }
        }.build()
        return _ChevronUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp16: ImageVector? = null
