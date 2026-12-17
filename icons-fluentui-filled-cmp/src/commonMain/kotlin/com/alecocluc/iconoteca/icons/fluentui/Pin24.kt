package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pin24: ImageVector
    get() {
        if (_Pin24 != null) {
            return _Pin24!!
        }
        _Pin24 = ImageVector.Builder(
            name = "Pin24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.07f, 7.76f)
                lineToRelative(-4.83f, -4.83f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.72f)
                lineTo(9.4f, 8.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.42f, 0.37f)
                lineTo(4.8f, 10.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.48f, 2.07f)
                lineToRelative(3.1f, 3.1f)
                lineTo(3f, 19.94f)
                verticalLineTo(21f)
                horizontalLineToRelative(1.06f)
                lineToRelative(4.44f, -4.44f)
                lineToRelative(3.1f, 3.1f)
                curveToRelative(0.66f, 0.66f, 1.77f, 0.4f, 2.07f, -0.47f)
                lineToRelative(1.44f, -4.17f)
                curveToRelative(0.06f, -0.18f, 0.2f, -0.33f, 0.37f, -0.42f)
                lineToRelative(4.87f, -2.44f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.72f, -4.4f)
                close()
            }
        }.build()
        return _Pin24!!
    }

@Suppress("ObjectPropertyName")
private var _Pin24: ImageVector? = null
