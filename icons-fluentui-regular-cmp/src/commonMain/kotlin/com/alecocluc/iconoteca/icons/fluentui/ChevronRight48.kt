package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronRight48: ImageVector
    get() {
        if (_ChevronRight48 != null) {
            return _ChevronRight48!!
        }
        _ChevronRight48 = ImageVector.Builder(
            name = "ChevronRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.12f, 39.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineTo(29.98f, 24f)
                lineTo(16.12f, 10.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(14.75f, 14.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineTo(17.88f, 39.63f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                close()
            }
        }.build()
        return _ChevronRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronRight48: ImageVector? = null
