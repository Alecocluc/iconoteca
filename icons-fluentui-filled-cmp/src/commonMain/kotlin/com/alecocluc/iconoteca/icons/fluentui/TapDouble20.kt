package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TapDouble20: ImageVector
    get() {
        if (_TapDouble20 != null) {
            return _TapDouble20!!
        }
        _TapDouble20 = ImageVector.Builder(
            name = "TapDouble20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 10.97f, 0.6f)
                curveToRelative(0.34f, 0.15f, 0.65f, 0.34f, 0.93f, 0.57f)
                arcTo(6.5f, 6.5f, 0f, true, false, 3.64f, 11.3f)
                curveToRelative(0.25f, -0.25f, 0.53f, -0.45f, 0.82f, -0.61f)
                arcTo(5.48f, 5.48f, 0f, false, true, 4f, 8.5f)
                close()
                moveToRelative(10f, 0f)
                lineToRelative(-0.01f, 0.33f)
                lineToRelative(-1f, -0.17f)
                lineToRelative(0.01f, -0.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -6.57f, 1.69f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -1.05f, 0.13f)
                arcTo(4.48f, 4.48f, 0f, false, true, 9.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 14f, 8.5f)
                close()
                moveToRelative(-6f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(2.08f)
                lineToRelative(2.94f, 0.51f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.91f, 3.33f)
                lineToRelative(-0.98f, 2.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.92f, 1.6f)
                lineToRelative(-1.52f, 0.26f)
                curveToRelative(-1.02f, 0.18f, -1.95f, -0.45f, -2.43f, -1.23f)
                arcTo(5.87f, 5.87f, 0f, false, false, 4.44f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.62f)
                curveToRelative(0.15f, -0.6f, 0.43f, -1.04f, 0.82f, -1.36f)
                curveToRelative(0.39f, -0.32f, 0.85f, -0.47f, 1.3f, -0.52f)
                curveToRelative(0.63f, -0.06f, 1.29f, 0.05f, 1.87f, 0.25f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _TapDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _TapDouble20: ImageVector? = null
