package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSort24: ImageVector
    get() {
        if (_ArrowSort24 != null) {
            return _ArrowSort24!!
        }
        _ArrowSort24 = ImageVector.Builder(
            name = "ArrowSort24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.29f, 4.3f)
                lineToRelative(-4f, 4f)
                lineToRelative(-0.08f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, 1.32f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, -0.08f)
                lineTo(6f, 7.4f)
                verticalLineToRelative(11.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.9f)
                lineToRelative(0.1f, -0.02f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -0.99f)
                verticalLineTo(7.42f)
                lineToRelative(2.28f, 2.29f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, -1.5f)
                lineToRelative(-4f, -4f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, 0.08f)
                close()
                moveTo(17f, 4f)
                lineToRelative(-0.12f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, 1f)
                verticalLineToRelative(11.57f)
                lineToRelative(-2.3f, -2.29f)
                lineToRelative(-0.09f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, 1.5f)
                lineToRelative(4f, 4f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, -0.08f)
                lineToRelative(4f, -4f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, -1.32f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, 0.08f)
                lineTo(18f, 16.6f)
                verticalLineTo(4.89f)
                arcTo(1f, 1f, 0f, false, false, 17f, 4f)
                close()
            }
        }.build()
        return _ArrowSort24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort24: ImageVector? = null
