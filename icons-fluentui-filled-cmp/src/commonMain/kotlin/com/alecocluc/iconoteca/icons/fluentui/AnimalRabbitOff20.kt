package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbitOff20: ImageVector
    get() {
        if (_AnimalRabbitOff20 != null) {
            return _AnimalRabbitOff20!!
        }
        _AnimalRabbitOff20 = ImageVector.Builder(
            name = "AnimalRabbitOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7.3f, 8.01f)
                curveToRelative(-0.44f, 0.02f, -0.86f, 0.13f, -1.25f, 0.3f)
                arcTo(2.12f, 2.12f, 0f, true, false, 4f, 11.22f)
                verticalLineToRelative(2.21f)
                curveTo(4f, 14.3f, 4.7f, 15f, 5.56f, 15f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.16f, -0.08f, -0.34f, -0.28f, -0.49f)
                curveToRelative(-0.2f, -0.15f, -0.49f, -0.26f, -0.82f, -0.26f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.4f)
                curveToRelative(0.54f, 0f, 1.05f, 0.17f, 1.43f, 0.47f)
                curveToRelative(0.39f, 0.3f, 0.67f, 0.74f, 0.67f, 1.28f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.74f)
                curveToRelative(0.43f, 0f, 0.82f, -0.18f, 1.1f, -0.45f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(14.06f, 10.39f)
                curveToRelative(-0.42f, 0.42f, -0.94f, 0.67f, -1.48f, 0.77f)
                lineToRelative(-5.3f, -5.3f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.47f, 0f, 0.92f, 0.09f, 1.33f, 0.25f)
                lineToRelative(0.08f, -0.13f)
                curveToRelative(0.11f, -0.19f, 0.23f, -0.4f, 0.38f, -0.55f)
                lineToRelative(-1.55f, -1.56f)
                arcToRelative(1.16f, 1.16f, 0f, true, true, 1.64f, -1.64f)
                lineToRelative(4.23f, 4.23f)
                arcToRelative(2.78f, 2.78f, 0f, false, true, 0f, 3.93f)
                close()
            }
        }.build()
        return _AnimalRabbitOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbitOff20: ImageVector? = null
