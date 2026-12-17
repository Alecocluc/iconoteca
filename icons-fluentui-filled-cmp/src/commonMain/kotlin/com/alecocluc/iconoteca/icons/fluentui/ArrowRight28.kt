package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight28: ImageVector
    get() {
        if (_ArrowRight28 != null) {
            return _ArrowRight28!!
        }
        _ArrowRight28 = ImageVector.Builder(
            name = "ArrowRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.7f, 4.29f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineTo(21.68f, 13f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(17.67f)
                lineToRelative(-7.37f, 7.29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.42f)
                lineToRelative(8.93f, -8.82f)
                curveToRelative(0.5f, -0.5f, 0.5f, -1.3f, 0f, -1.78f)
                lineTo(15.7f, 4.29f)
                close()
            }
        }.build()
        return _ArrowRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight28: ImageVector? = null
