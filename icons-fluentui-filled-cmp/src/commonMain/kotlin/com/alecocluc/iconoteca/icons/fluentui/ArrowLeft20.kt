package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowLeft20: ImageVector
    get() {
        if (_ArrowLeft20 != null) {
            return _ArrowLeft20!!
        }
        _ArrowLeft20 = ImageVector.Builder(
            name = "ArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.73f, 16.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, -1.1f)
                lineToRelative(-5.24f, -4.95f)
                horizontalLineToRelative(12.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(4.52f)
                lineToRelative(5.24f, -4.96f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8.73f, 3.2f)
                lineTo(2.31f, 9.27f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.46f)
                lineToRelative(6.42f, 6.07f)
                close()
            }
        }.build()
        return _ArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft20: ImageVector? = null
