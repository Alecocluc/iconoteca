package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd12: ImageVector
    get() {
        if (_CallEnd12 != null) {
            return _CallEnd12!!
        }
        _CallEnd12 = ImageVector.Builder(
            name = "CallEnd12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                curveToRelative(-1.3f, 0f, -2.57f, 0.26f, -3.5f, 0.74f)
                curveTo(1.59f, 4.21f, 0.83f, 5f, 1.03f, 6.08f)
                lineToRelative(0.1f, 0.65f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.78f, 8f)
                lineToRelative(0.77f, -0.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -1.27f)
                lineToRelative(0.09f, -0.53f)
                curveTo(5.16f, 6.06f, 5.5f, 6f, 6f, 6f)
                reflectiveCurveToRelative(0.84f, 0.06f, 1.04f, 0.12f)
                lineToRelative(0.09f, 0.53f)
                curveToRelative(0.1f, 0.68f, 0.65f, 1.2f, 1.33f, 1.27f)
                lineToRelative(0.77f, 0.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.63f, -1.26f)
                lineToRelative(0.1f, -0.65f)
                curveToRelative(0.21f, -1.08f, -0.55f, -1.87f, -1.46f, -2.34f)
                arcTo(7.92f, 7.92f, 0f, false, false, 6f, 3f)
                close()
            }
        }.build()
        return _CallEnd12!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd12: ImageVector? = null
