package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleRight20: ImageVector
    get() {
        if (_ChevronCircleRight20 != null) {
            return _ChevronCircleRight20!!
        }
        _ChevronCircleRight20 = ImageVector.Builder(
            name = "ChevronCircleRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 17f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 14f)
                close()
                moveToRelative(-8f, -7f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(6.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(11.29f, 10f)
                lineToRelative(-3.14f, 3.15f)
                close()
            }
        }.build()
        return _ChevronCircleRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleRight20: ImageVector? = null
