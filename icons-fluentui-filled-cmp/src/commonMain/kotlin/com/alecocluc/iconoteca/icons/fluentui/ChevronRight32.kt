package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronRight32: ImageVector
    get() {
        if (_ChevronRight32 != null) {
            return _ChevronRight32!!
        }
        _ChevronRight32 = ImageVector.Builder(
            name = "ChevronRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.12f, 26.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineTo(19.98f, 16f)
                lineToRelative(-8.86f, -8.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(9.75f, 9.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-9.75f, 9.75f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                close()
            }
        }.build()
        return _ChevronRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight32: ImageVector? = null
