package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp24: ImageVector
    get() {
        if (_ChevronCircleUp24 != null) {
            return _ChevronCircleUp24!!
        }
        _ChevronCircleUp24 = ImageVector.Builder(
            name = "ChevronCircleUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, -17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, 17f)
                close()
                moveToRelative(-4.53f, -6.47f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineTo(12f, 10.56f)
                lineToRelative(3.47f, 3.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                close()
            }
        }.build()
        return _ChevronCircleUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp24: ImageVector? = null
