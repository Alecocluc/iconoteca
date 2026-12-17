package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronCircleDown48: ImageVector
    get() {
        if (_ChevronCircleDown48 != null) {
            return _ChevronCircleDown48!!
        }
        _ChevronCircleDown48 = ImageVector.Builder(
            name = "ChevronCircleDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(-8.62f, -23.63f)
                lineTo(24f, 28.98f)
                lineToRelative(8.62f, -8.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-9.5f, 9.5f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                close()
            }
        }.build()
        return _ChevronCircleDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleDown48: ImageVector? = null
