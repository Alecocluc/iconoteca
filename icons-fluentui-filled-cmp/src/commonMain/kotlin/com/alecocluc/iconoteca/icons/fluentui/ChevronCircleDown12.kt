package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronCircleDown12: ImageVector
    get() {
        if (_ChevronCircleDown12 != null) {
            return _ChevronCircleDown12!!
        }
        _ChevronCircleDown12 = ImageVector.Builder(
            name = "ChevronCircleDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcTo(5f, 5f, 0f, false, true, 6f, 1f)
                close()
                moveToRelative(1.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(6f, 6.29f)
                lineTo(4.85f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.5f, -1.5f)
                close()
            }
        }.build()
        return _ChevronCircleDown12!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown12: ImageVector? = null
