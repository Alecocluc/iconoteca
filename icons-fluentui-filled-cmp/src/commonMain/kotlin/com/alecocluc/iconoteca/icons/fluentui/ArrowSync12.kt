package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSync12: ImageVector
    get() {
        if (_ArrowSync12 != null) {
            return _ArrowSync12!!
        }
        _ArrowSync12 = ImageVector.Builder(
            name = "ArrowSync12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.42f, 2.92f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0f, -0.84f)
                lineTo(6.17f, 0.83f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.85f, 0.84f)
                lineToRelative(0.25f, 0.25f)
                arcTo(4.1f, 4.1f, 0f, false, false, 2.82f, 8.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.93f, -0.76f)
                arcToRelative(2.9f, 2.9f, 0f, false, true, 1.76f, -4.7f)
                lineToRelative(-0.19f, 0.2f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.85f, 0.84f)
                lineToRelative(1.25f, -1.25f)
                close()
                moveToRelative(0.7f, 0.24f)
                arcTo(0.6f, 0.6f, 0f, false, false, 8.1f, 4f)
                arcTo(2.9f, 2.9f, 0f, false, true, 6.5f, 8.86f)
                lineToRelative(0.18f, -0.19f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.85f, -0.84f)
                lineTo(4.57f, 9.08f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0f, 0.84f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.85f, -0.84f)
                lineToRelative(-0.25f, -0.25f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 2.55f, -6.9f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.85f, -0.02f)
                close()
            }
        }.build()
        return _ArrowSync12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync12: ImageVector? = null
