package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowLeft28: ImageVector
    get() {
        if (_ArrowLeft28 != null) {
            return _ArrowLeft28!!
        }
        _ArrowLeft28 = ImageVector.Builder(
            name = "ArrowLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.73f, 4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 1.1f)
                lineTo(5.5f, 13.24f)
                horizontalLineToRelative(18.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.5f)
                lineToRelative(8.27f, 7.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 1.08f)
                lineToRelative(-9.42f, -9.07f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.44f)
                lineToRelative(9.42f, -9.07f)
                close()
            }
        }.build()
        return _ArrowLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft28: ImageVector? = null
