package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDoubleUp16: ImageVector
    get() {
        if (_ChevronDoubleUp16 != null) {
            return _ChevronDoubleUp16!!
        }
        _ChevronDoubleUp16 = ImageVector.Builder(
            name = "ChevronDoubleUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                lineToRelative(4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(8f, 8.81f)
                lineToRelative(-3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.25f, -4.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 7f)
                close()
                moveToRelative(0f, -4.5f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                lineToRelative(4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(8f, 4.31f)
                lineTo(4.28f, 8.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.25f, -4.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 2.5f)
                close()
            }
        }.build()
        return _ChevronDoubleUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleUp16: ImageVector? = null
