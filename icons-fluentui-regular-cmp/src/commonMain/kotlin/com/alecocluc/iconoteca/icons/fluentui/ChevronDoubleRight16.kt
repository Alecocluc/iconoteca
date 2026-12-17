package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDoubleRight16: ImageVector
    get() {
        if (_ChevronDoubleRight16 != null) {
            return _ChevronDoubleRight16!!
        }
        _ChevronDoubleRight16 = ImageVector.Builder(
            name = "ChevronDoubleRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.65f, 3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(7.79f, 8f)
                lineTo(3.65f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, 0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.25f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.79f, 8f)
                lineTo(7.65f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChevronDoubleRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleRight16: ImageVector? = null
