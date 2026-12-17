package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleDown28: ImageVector
    get() {
        if (_ChevronCircleDown28 != null) {
            return _ChevronCircleDown28!!
        }
        _ChevronCircleDown28 = ImageVector.Builder(
            name = "ChevronCircleDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-4.97f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(5.5f, 5.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(14f, 16.19f)
                lineToRelative(-4.97f, -4.97f)
                close()
            }
        }.build()
        return _ChevronCircleDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown28: ImageVector? = null
