package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowBrush20: ImageVector
    get() {
        if (_WindowBrush20 != null) {
            return _WindowBrush20!!
        }
        _WindowBrush20 = ImageVector.Builder(
            name = "WindowBrush20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.44f, 7.58f)
                curveToRelative(0.39f, -0.1f, 0.92f, -0.16f, 1.28f, 0.2f)
                reflectiveCurveToRelative(0.3f, 0.9f, 0.2f, 1.28f)
                arcToRelative(6f, 6f, 0f, false, true, -0.68f, 1.47f)
                arcToRelative(20.37f, 20.37f, 0f, false, true, -2.94f, 3.62f)
                curveToRelative(-0.36f, 0.36f, -0.9f, 0.9f, -1.5f, 1.18f)
                arcToRelative(2f, 2f, 0f, false, true, -0.85f, 0.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.68f, 2.24f)
                lineToRelative(-0.15f, 0.15f)
                arcToRelative(4.02f, 4.02f, 0f, false, true, -6.01f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.25f, -0.8f)
                curveToRelative(1.07f, -0.31f, 1.38f, -0.65f, 1.55f, -0.92f)
                curveToRelative(0.11f, -0.18f, 0.16f, -0.33f, 0.29f, -0.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.78f, -1.46f)
                curveToRelative(0f, -0.3f, 0.07f, -0.6f, 0.19f, -0.84f)
                curveToRelative(0.28f, -0.62f, 0.82f, -1.15f, 1.18f, -1.5f)
                arcToRelative(20.37f, 20.37f, 0f, false, true, 3.62f, -2.95f)
                arcToRelative(6.01f, 6.01f, 0f, false, true, 1.47f, -0.68f)
                close()
                moveToRelative(-5.88f, 7.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                curveToRelative(-0.16f, 0.16f, -0.25f, 0.32f, -0.34f, 0.5f)
                curveToRelative(-0.08f, 0.17f, -0.2f, 0.45f, -0.34f, 0.68f)
                curveToRelative(-0.26f, 0.42f, -0.65f, 0.79f, -1.37f, 1.1f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 4.16f, -0.15f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.13f)
                close()
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.66f)
                curveToRelative(-0.27f, 0.09f, -0.54f, 0.2f, -0.82f, 0.34f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 1.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.45f, 0.9f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14.01f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _WindowBrush20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowBrush20: ImageVector? = null
