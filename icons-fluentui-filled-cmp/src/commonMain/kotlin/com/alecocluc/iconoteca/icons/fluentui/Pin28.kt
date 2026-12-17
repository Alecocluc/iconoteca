package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pin28: ImageVector
    get() {
        if (_Pin28 != null) {
            return _Pin28!!
        }
        _Pin28 = ImageVector.Builder(
            name = "Pin28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.04f, 3.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.24f, 0.9f)
                lineToRelative(-2.55f, 5.4f)
                curveToRelative(-0.2f, 0.4f, -0.53f, 0.72f, -0.95f, 0.88f)
                lineToRelative(-4.13f, 1.59f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.61f, 2.87f)
                lineToRelative(3.13f, 3.13f)
                lineTo(3f, 23.94f)
                verticalLineTo(25f)
                horizontalLineToRelative(1.06f)
                lineToRelative(5.69f, -5.69f)
                lineToRelative(3.13f, 3.13f)
                curveToRelative(0.9f, 0.9f, 2.42f, 0.57f, 2.87f, -0.6f)
                lineToRelative(1.6f, -4.14f)
                curveToRelative(0.15f, -0.42f, 0.47f, -0.76f, 0.88f, -0.95f)
                lineToRelative(5.38f, -2.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.91f, -5.24f)
                lineToRelative(-5.48f, -5.48f)
                close()
            }
        }.build()
        return _Pin28!!
    }

@Suppress("ObjectPropertyName")
private var _Pin28: ImageVector? = null
