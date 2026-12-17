package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDownUp24: ImageVector
    get() {
        if (_ChevronDownUp24 != null) {
            return _ChevronDownUp24!!
        }
        _ChevronDownUp24 = ImageVector.Builder(
            name = "ChevronDownUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.28f, 2.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(6.25f, 6.25f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(6.25f, -6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(12f, 8.69f)
                lineTo(6.28f, 2.97f)
                close()
                moveToRelative(0f, 18.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(6.25f, -6.25f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(6.25f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(12f, 15.31f)
                lineToRelative(-5.72f, 5.72f)
                close()
            }
        }.build()
        return _ChevronDownUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDownUp24: ImageVector? = null
