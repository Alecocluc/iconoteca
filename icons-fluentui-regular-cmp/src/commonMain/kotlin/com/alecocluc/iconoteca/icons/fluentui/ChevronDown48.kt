package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronDown48: ImageVector
    get() {
        if (_ChevronDown48 != null) {
            return _ChevronDown48!!
        }
        _ChevronDown48 = ImageVector.Builder(
            name = "ChevronDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.37f, 16.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(14.75f, 14.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(14.75f, -14.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(24f, 29.98f)
                lineTo(10.13f, 16.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                close()
            }
        }.build()
        return _ChevronDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown48: ImageVector? = null
