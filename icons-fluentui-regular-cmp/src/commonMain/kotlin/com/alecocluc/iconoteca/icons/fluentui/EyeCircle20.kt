package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeCircle20: ImageVector
    get() {
        if (_EyeCircle20 != null) {
            return _EyeCircle20!!
        }
        _EyeCircle20 = ImageVector.Builder(
            name = "EyeCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(1.48f, 0f, 2.72f, 0.86f, 3.57f, 1.71f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, 1.3f, 1.8f)
                curveToRelative(0.06f, 0.13f, 0.13f, 0.31f, 0.13f, 0.49f)
                reflectiveCurveToRelative(-0.07f, 0.36f, -0.13f, 0.5f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, -1.3f, 1.8f)
                arcToRelative(5.19f, 5.19f, 0f, false, true, -3.57f, 1.7f)
                arcToRelative(5.19f, 5.19f, 0f, false, true, -3.57f, -1.71f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, -1.3f, -1.8f)
                arcTo(1.3f, 1.3f, 0f, false, true, 5f, 10f)
                curveToRelative(0f, -0.18f, 0.07f, -0.36f, 0.13f, -0.5f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, 1.3f, -1.8f)
                arcTo(5.19f, 5.19f, 0f, false, true, 10f, 6.01f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(-1.1f, 0f, -2.1f, 0.64f, -2.86f, 1.41f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, -1.1f, 1.5f)
                lineToRelative(-0.03f, 0.09f)
                lineToRelative(0.03f, 0.1f)
                lineToRelative(0.22f, 0.4f)
                curveToRelative(0.2f, 0.31f, 0.5f, 0.7f, 0.88f, 1.09f)
                curveTo(7.9f, 12.36f, 8.91f, 13f, 10f, 13f)
                curveToRelative(1.1f, 0f, 2.1f, -0.64f, 2.86f, -1.41f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 1.1f, -1.5f)
                lineToRelative(0.03f, -0.09f)
                lineToRelative(-0.03f, -0.1f)
                lineToRelative(-0.22f, -0.4f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, -0.88f, -1.09f)
                curveTo(12.1f, 7.64f, 11.09f, 7f, 10f, 7f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _EyeCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeCircle20: ImageVector? = null
