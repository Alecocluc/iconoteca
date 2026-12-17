package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUp24: ImageVector
    get() {
        if (_ChevronUp24 != null) {
            return _ChevronUp24!!
        }
        _ChevronUp24 = ImageVector.Builder(
            name = "ChevronUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.22f, 15.53f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineTo(12f, 8.81f)
                lineToRelative(6.72f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-7.25f, -7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-7.25f, 7.25f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                close()
            }
        }.build()
        return _ChevronUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp24: ImageVector? = null
