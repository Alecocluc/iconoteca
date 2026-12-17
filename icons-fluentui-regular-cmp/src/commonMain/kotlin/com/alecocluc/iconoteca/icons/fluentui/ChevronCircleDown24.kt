package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleDown24: ImageVector
    get() {
        if (_ChevronCircleDown24 != null) {
            return _ChevronCircleDown24!!
        }
        _ChevronCircleDown24 = ImageVector.Builder(
            name = "ChevronCircleDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveTo(7.47f, 9.97f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(12f, 13.44f)
                lineToRelative(3.47f, -3.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _ChevronCircleDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown24: ImageVector? = null
