package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight20: ImageVector
    get() {
        if (_ChevronRight20 != null) {
            return _ChevronRight20!!
        }
        _ChevronRight20 = ImageVector.Builder(
            name = "ChevronRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.73f, 4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.03f)
                lineToRelative(5f, 5.25f)
                curveToRelative(0.28f, 0.3f, 0.28f, 0.75f, 0f, 1.04f)
                lineToRelative(-5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.08f, -1.04f)
                lineTo(12.2f, 10f)
                lineToRelative(-4.5f, -4.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.02f, -1.06f)
                close()
            }
        }.build()
        return _ChevronRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight20: ImageVector? = null
