package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents20: ImageVector
    get() {
        if (_Agents20 != null) {
            return _Agents20!!
        }
        _Agents20 = ImageVector.Builder(
            name = "Agents20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.08f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, 0.67f, -1.24f)
                lineToRelative(3.4f, -12.75f)
                verticalLineTo(4f)
                curveToRelative(0.07f, -0.2f, 0f, -0.53f, -0.31f, -0.6f)
                curveToRelative(-0.36f, -0.09f, -0.55f, 0.09f, -0.64f, 0.28f)
                arcToRelative(1f, 1f, 0f, false, false, -0.02f, 0.07f)
                lineTo(8.78f, 16.5f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, -3.65f, 0.56f)
                lineToRelative(-3.86f, -6.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -1.86f)
                lineTo(5.2f, 2.82f)
                curveTo(5.53f, 2.3f, 6.09f, 2f, 6.69f, 2f)
                horizontalLineToRelative(4.23f)
                arcToRelative(3f, 3f, 0f, false, false, -0.67f, 1.24f)
                lineToRelative(-3.4f, 12.75f)
                verticalLineTo(16f)
                curveToRelative(-0.07f, 0.2f, 0f, 0.53f, 0.31f, 0.6f)
                curveToRelative(0.36f, 0.09f, 0.55f, -0.09f, 0.63f, -0.28f)
                arcToRelative(1f, 1f, 0f, false, false, 0.03f, -0.07f)
                lineToRelative(3.4f, -12.76f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, 3.64f, -0.55f)
                lineToRelative(3.93f, 6.3f)
                curveToRelative(0.29f, 0.47f, 0.29f, 1.05f, 0f, 1.52f)
                lineToRelative(-4f, 6.42f)
                curveToRelative(-0.32f, 0.5f, -0.88f, 0.82f, -1.48f, 0.82f)
                horizontalLineTo(9.08f)
                close()
            }
        }.build()
        return _Agents20!!
    }

@Suppress("ObjectPropertyName")
private var _Agents20: ImageVector? = null
