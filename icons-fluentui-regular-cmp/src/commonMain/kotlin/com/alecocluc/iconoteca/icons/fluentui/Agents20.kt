package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents20: ImageVector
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
                moveTo(5.2f, 2.82f)
                curveTo(5.54f, 2.3f, 6.1f, 2f, 6.7f, 2f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.69f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.13f, -0.63f, 0.35f)
                lineTo(2.1f, 9.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.8f)
                lineToRelative(3.87f, 6.13f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, 1.84f, -0.28f)
                lineToRelative(3.4f, -12.76f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, 3.65f, -0.54f)
                lineToRelative(3.92f, 6.3f)
                curveToRelative(0.29f, 0.46f, 0.29f, 1.04f, 0f, 1.5f)
                lineToRelative(-4f, 6.43f)
                curveToRelative(-0.32f, 0.5f, -0.88f, 0.82f, -1.48f, 0.82f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                curveToRelative(0.27f, 0f, 0.5f, -0.13f, 0.64f, -0.35f)
                lineToRelative(4f, -6.42f)
                arcToRelative(0.43f, 0.43f, 0f, false, false, 0f, -0.46f)
                lineToRelative(-3.92f, -6.3f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.84f, 0.28f)
                lineTo(8.78f, 16.5f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, -3.65f, 0.56f)
                lineToRelative(-3.86f, -6.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -1.86f)
                lineTo(5.2f, 2.82f)
                close()
            }
        }.build()
        return _Agents20!!
    }

@Suppress("ObjectPropertyName")
private var _Agents20: ImageVector? = null
