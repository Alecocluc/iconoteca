package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleLeft24: ImageVector
    get() {
        if (_ChevronCircleLeft24 != null) {
            return _ChevronCircleLeft24!!
        }
        _ChevronCircleLeft24 = ImageVector.Builder(
            name = "ChevronCircleLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
                moveToRelative(-6.47f, 4.53f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(10.56f, 12f)
                lineToRelative(3.47f, -3.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _ChevronCircleLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleLeft24: ImageVector? = null
