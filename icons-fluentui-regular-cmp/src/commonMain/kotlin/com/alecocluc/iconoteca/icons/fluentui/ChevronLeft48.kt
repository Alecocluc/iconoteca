package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronLeft48: ImageVector
    get() {
        if (_ChevronLeft48 != null) {
            return _ChevronLeft48!!
        }
        _ChevronLeft48 = ImageVector.Builder(
            name = "ChevronLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31.88f, 8.37f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(18.02f, 24f)
                lineToRelative(13.86f, 13.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(15.37f, 24.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineTo(30.12f, 8.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _ChevronLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLeft48: ImageVector? = null
