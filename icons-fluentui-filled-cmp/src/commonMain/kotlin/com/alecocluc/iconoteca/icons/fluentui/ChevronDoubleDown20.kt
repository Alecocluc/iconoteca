package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronDoubleDown20: ImageVector
    get() {
        if (_ChevronDoubleDown20 != null) {
            return _ChevronDoubleDown20!!
        }
        _ChevronDoubleDown20 = ImageVector.Builder(
            name = "ChevronDoubleDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.72f, 9.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-5.25f, 5.25f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-5.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(10f, 14.69f)
                lineToRelative(4.72f, -4.72f)
                close()
                moveToRelative(0f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-5.25f, 5.25f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineTo(4.22f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineTo(10f, 9.19f)
                lineToRelative(4.72f, -4.72f)
                close()
            }
        }.build()
        return _ChevronDoubleDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleDown20: ImageVector? = null
