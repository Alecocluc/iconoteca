package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight16: ImageVector
    get() {
        if (_ArrowRight16 != null) {
            return _ArrowRight16!!
        }
        _ArrowRight16 = ImageVector.Builder(
            name = "ArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.79f)
                lineTo(8.25f, 4.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -1.12f)
                lineTo(14f, 7.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.12f)
                lineTo(9.25f, 12.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1f, -1.12f)
                lineToRelative(3.29f, -2.94f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 8f)
                close()
            }
        }.build()
        return _ArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight16: ImageVector? = null
