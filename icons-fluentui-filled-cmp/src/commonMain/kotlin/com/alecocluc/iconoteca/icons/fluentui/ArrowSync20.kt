package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSync20: ImageVector
    get() {
        if (_ArrowSync20 != null) {
            return _ArrowSync20!!
        }
        _ArrowSync20 = ImageVector.Builder(
            name = "ArrowSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.89f, 3.75f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -3.63f, 11.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, 1.2f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, 4f, -13.93f)
                lineToRelative(-0.6f, -0.59f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9.82f, 0.63f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(9.82f, 5.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(9.9f, 3.75f)
                close()
                moveToRelative(0.22f, 12.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 3.63f, -11.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.9f, -1.2f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -4f, 13.93f)
                lineToRelative(0.6f, 0.59f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.12f, -2.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.07f)
                lineToRelative(-1.13f, 1.12f)
                close()
            }
        }.build()
        return _ArrowSync20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync20: ImageVector? = null
