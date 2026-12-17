package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight12: ImageVector
    get() {
        if (_ArrowRight12 != null) {
            return _ArrowRight12!!
        }
        _ArrowRight12 = ImageVector.Builder(
            name = "ArrowRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.94f)
                lineTo(6.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(7.28f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.97f, -1.97f)
                horizontalLineTo(2.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1.5f, 6f)
                close()
            }
        }.build()
        return _ArrowRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight12: ImageVector? = null
