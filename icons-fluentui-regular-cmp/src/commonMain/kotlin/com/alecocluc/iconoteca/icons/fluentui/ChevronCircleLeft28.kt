package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleLeft28: ImageVector
    get() {
        if (_ChevronCircleLeft28 != null) {
            return _ChevronCircleLeft28!!
        }
        _ChevronCircleLeft28 = ImageVector.Builder(
            name = "ChevronCircleLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, -21f)
                close()
                moveTo(26f, 14f)
                arcToRelative(12f, 12f, 0f, true, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                close()
                moveToRelative(-9.22f, -4.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-5.5f, 5.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(11.81f, 14f)
                lineToRelative(4.97f, -4.97f)
                close()
            }
        }.build()
        return _ChevronCircleLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleLeft28: ImageVector? = null
