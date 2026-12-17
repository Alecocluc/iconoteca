package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRedo16: ImageVector
    get() {
        if (_ArrowRedo16 != null) {
            return _ArrowRedo16!!
        }
        _ArrowRedo16 = ImageVector.Builder(
            name = "ArrowRedo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.1f)
                lineTo(8.83f, 3.16f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(4.23f, 7.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, -3.54f)
                lineToRelative(2.27f, 2.27f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.4f)
                curveToRelative(0.47f, 0f, 0.85f, -0.38f, 0.85f, -0.85f)
                verticalLineToRelative(-4.4f)
                close()
            }
        }.build()
        return _ArrowRedo16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo16: ImageVector? = null
