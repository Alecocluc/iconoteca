package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDown32: ImageVector
    get() {
        if (_ChevronDown32 != null) {
            return _ChevronDown32!!
        }
        _ChevronDown32 = ImageVector.Builder(
            name = "ChevronDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.37f, 11.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineTo(16f, 19.98f)
                lineToRelative(8.87f, -8.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-9.75f, 9.75f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-9.75f, -9.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
            }
        }.build()
        return _ChevronDown32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown32: ImageVector? = null
