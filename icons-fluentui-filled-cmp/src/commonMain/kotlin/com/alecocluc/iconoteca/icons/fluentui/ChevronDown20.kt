package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown20: ImageVector
    get() {
        if (_ChevronDown20 != null) {
            return _ChevronDown20!!
        }
        _ChevronDown20 = ImageVector.Builder(
            name = "ChevronDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.8f, 7.73f)
                curveToRelative(0.28f, 0.3f, 0.27f, 0.78f, -0.03f, 1.06f)
                lineToRelative(-5.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0f)
                lineToRelative(-5.25f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -1.08f)
                lineTo(10f, 12.2f)
                lineToRelative(4.73f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.02f)
                close()
            }
        }.build()
        return _ChevronDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown20: ImageVector? = null
