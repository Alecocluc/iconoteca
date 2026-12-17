package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleRight20: ImageVector
    get() {
        if (_ChevronDoubleRight20 != null) {
            return _ChevronDoubleRight20!!
        }
        _ChevronDoubleRight20 = ImageVector.Builder(
            name = "ChevronDoubleRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.65f, 4.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.79f, 10f)
                lineTo(4.65f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(14.79f, 10f)
                lineTo(9.65f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChevronDoubleRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleRight20: ImageVector? = null
