package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChevronCircleRight12: ImageVector
    get() {
        if (_ChevronCircleRight12 != null) {
            return _ChevronCircleRight12!!
        }
        _ChevronCircleRight12 = ImageVector.Builder(
            name = "ChevronCircleRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(4.85f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.29f, 6f)
                lineTo(5.15f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
            }
        }.build()
        return _ChevronCircleRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleRight12: ImageVector? = null
