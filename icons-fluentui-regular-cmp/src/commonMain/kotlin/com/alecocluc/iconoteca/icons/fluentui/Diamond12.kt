package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond12: ImageVector
    get() {
        if (_Diamond12 != null) {
            return _Diamond12!!
        }
        _Diamond12 = ImageVector.Builder(
            name = "Diamond12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.59f, 1.09f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveToRelative(2.12f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineTo(1.8f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineTo(6.7f, 1.8f)
                close()
            }
        }.build()
        return _Diamond12!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond12: ImageVector? = null
