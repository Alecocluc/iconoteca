package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenOff24: ImageVector
    get() {
        if (_PenOff24 != null) {
            return _PenOff24!!
        }
        _PenOff24 = ImageVector.Builder(
            name = "PenOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14f, 15.06f)
                lineToRelative(6.72f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(8.94f, 10f)
                lineToRelative(-5f, 5f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.06f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(5f, -2.53f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -4.6f)
                lineToRelative(0.9f, -0.88f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.07f, -5.06f)
                lineToRelative(-4.83f, 4.83f)
                lineToRelative(5.06f, 5.06f)
                lineTo(19f, 10.06f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.79f, 0f, 2.47f)
                close()
            }
        }.build()
        return _PenOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff24: ImageVector? = null
