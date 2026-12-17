package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowPrevious24: ImageVector
    get() {
        if (_ArrowPrevious24 != null) {
            return _ArrowPrevious24!!
        }
        _ArrowPrevious24 = ImageVector.Builder(
            name = "ArrowPrevious24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0.12f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(12.7f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.31f, -0.09f)
                lineToRelative(-0.1f, 0.08f)
                lineToRelative(-8f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, 1.32f)
                lineToRelative(0.08f, 0.1f)
                lineToRelative(8f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, -1.32f)
                lineToRelative(-0.08f, -0.1f)
                lineTo(11.4f, 12f)
                lineToRelative(7.3f, -7.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
            }
        }.build()
        return _ArrowPrevious24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious24: ImageVector? = null
