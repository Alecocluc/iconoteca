package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSync12: ImageVector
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
                moveTo(7.35f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(6.1f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.4f, 0.4f)
                arcToRelative(4f, 4f, 0f, false, false, -2.9f, 6.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, -0.63f)
                arcTo(3f, 3f, 0f, false, true, 5.79f, 3f)
                lineToRelative(-0.4f, 0.39f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, 0.7f)
                lineToRelative(1.25f, -1.25f)
                close()
                moveToRelative(0.84f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, 0.7f)
                arcTo(3f, 3f, 0f, false, true, 6.22f, 9f)
                lineToRelative(0.38f, -0.39f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(4.65f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(5.9f, 11.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(4f, 4f, 0f, false, false, 2.7f, -6.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.02f)
                close()
            }
        }.build()
        return _ArrowSync12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync12: ImageVector? = null
