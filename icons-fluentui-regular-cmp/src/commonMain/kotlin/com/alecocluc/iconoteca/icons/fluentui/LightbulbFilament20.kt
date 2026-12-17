package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbFilament20: ImageVector
    get() {
        if (_LightbulbFilament20 != null) {
            return _LightbulbFilament20!!
        }
        _LightbulbFilament20 = ImageVector.Builder(
            name = "LightbulbFilament20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(3.35f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.71f, 0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.71f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineToRelative(0.7f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-0.7f, -0.7f)
                close()
                moveTo(10f, 2f)
                curveToRelative(3.31f, 0f, 6f, 2.6f, 6f, 5.8f)
                curveToRelative(0f, 1.68f, -0.75f, 3.22f, -2.2f, 4.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.2f)
                lineToRelative(-0.02f, 0.09f)
                lineToRelative(-0.94f, 3.92f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.38f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.93f, -3.91f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.17f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                lineTo(4f, 7.8f)
                verticalLineToRelative(-0.2f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10f, 2f)
                close()
                moveTo(7.96f, 15f)
                lineToRelative(0.31f, 1.33f)
                lineToRelative(0.03f, 0.1f)
                curveToRelative(0.1f, 0.3f, 0.38f, 0.52f, 0.71f, 0.56f)
                lineToRelative(0.12f, 0.01f)
                horizontalLineToRelative(1.81f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, 0.75f, -0.53f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(0.32f, -1.37f)
                horizontalLineTo(7.96f)
                close()
                moveTo(10f, 3f)
                arcToRelative(4.92f, 4.92f, 0f, false, false, -4.98f, 4.41f)
                lineTo(5f, 7.63f)
                verticalLineTo(8f)
                curveToRelative(0.06f, 1.3f, 0.68f, 2.52f, 1.9f, 3.67f)
                curveToRelative(0.18f, 0.17f, 0.32f, 0.4f, 0.4f, 0.64f)
                lineToRelative(0.05f, 0.15f)
                lineToRelative(0.37f, 1.54f)
                horizontalLineTo(9.5f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.79f)
                lineToRelative(0.38f, -1.61f)
                lineToRelative(0.05f, -0.16f)
                curveToRelative(0.09f, -0.21f, 0.22f, -0.4f, 0.39f, -0.56f)
                curveTo(14.38f, 10.47f, 15f, 9.18f, 15f, 7.8f)
                arcTo(4.9f, 4.9f, 0f, false, false, 10f, 3f)
                close()
            }
        }.build()
        return _LightbulbFilament20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament20: ImageVector? = null
