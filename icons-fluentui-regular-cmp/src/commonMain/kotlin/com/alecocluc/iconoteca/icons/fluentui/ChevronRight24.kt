package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronRight24: ImageVector
    get() {
        if (_ChevronRight24 != null) {
            return _ChevronRight24!!
        }
        _ChevronRight24 = ImageVector.Builder(
            name = "ChevronRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.47f, 4.22f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineTo(15.19f, 12f)
                lineToRelative(-6.72f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(7.25f, -7.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(9.53f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _ChevronRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight24: ImageVector? = null
