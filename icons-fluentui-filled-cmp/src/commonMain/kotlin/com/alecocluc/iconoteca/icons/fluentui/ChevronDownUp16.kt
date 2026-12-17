package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDownUp16: ImageVector
    get() {
        if (_ChevronDownUp16 != null) {
            return _ChevronDownUp16!!
        }
        _ChevronDownUp16 = ImageVector.Builder(
            name = "ChevronDownUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.78f, 3.53f)
                lineTo(8.53f, 6.78f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineTo(4.22f, 3.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(8f, 5.19f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
                moveTo(8.53f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 10.81f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(8.53f, 9.22f)
                close()
            }
        }.build()
        return _ChevronDownUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDownUp16: ImageVector? = null
