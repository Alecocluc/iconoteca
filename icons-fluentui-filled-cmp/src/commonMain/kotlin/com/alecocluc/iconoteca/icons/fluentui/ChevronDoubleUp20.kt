package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDoubleUp20: ImageVector
    get() {
        if (_ChevronDoubleUp20 != null) {
            return _ChevronDoubleUp20!!
        }
        _ChevronDoubleUp20 = ImageVector.Builder(
            name = "ChevronDoubleUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.47f, 9.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(5.25f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(10f, 10.81f)
                lineToRelative(-4.72f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(5.25f, -5.25f)
                close()
                moveToRelative(0f, -5.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(5.25f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(10f, 5.31f)
                lineToRelative(-4.72f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(5.25f, -5.25f)
                close()
            }
        }.build()
        return _ChevronDoubleUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleUp20: ImageVector? = null
