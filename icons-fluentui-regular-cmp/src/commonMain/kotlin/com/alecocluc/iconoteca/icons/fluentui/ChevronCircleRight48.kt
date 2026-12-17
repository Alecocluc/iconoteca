package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleRight48: ImageVector
    get() {
        if (_ChevronCircleRight48 != null) {
            return _ChevronCircleRight48!!
        }
        _ChevronCircleRight48 = ImageVector.Builder(
            name = "ChevronCircleRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 41.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 0f, -35f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, 0f, 35f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, false, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -40f, 0f)
                close()
                moveToRelative(16.37f, 8.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(9.5f, -9.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(28.98f, 24f)
                lineToRelative(-8.61f, 8.62f)
                close()
            }
        }.build()
        return _ChevronCircleRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleRight48: ImageVector? = null
