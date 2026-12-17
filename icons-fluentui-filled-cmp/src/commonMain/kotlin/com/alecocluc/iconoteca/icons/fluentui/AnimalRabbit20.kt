package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbit20: ImageVector
    get() {
        if (_AnimalRabbit20 != null) {
            return _AnimalRabbit20!!
        }
        _AnimalRabbit20 = ImageVector.Builder(
            name = "AnimalRabbit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.68f, 4.38f)
                lineToRelative(4.23f, 4.23f)
                arcToRelative(2.78f, 2.78f, 0f, false, true, -2.6f, 4.67f)
                verticalLineToRelative(0.16f)
                curveToRelative(0f, 0.86f, -0.7f, 1.56f, -1.57f, 1.56f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.54f, -0.28f, -0.98f, -0.67f, -1.28f)
                curveToRelative(-0.38f, -0.3f, -0.9f, -0.47f, -1.43f, -0.47f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(1.4f)
                curveToRelative(0.33f, 0f, 0.62f, 0.1f, 0.82f, 0.26f)
                curveToRelative(0.2f, 0.15f, 0.28f, 0.33f, 0.28f, 0.49f)
                verticalLineTo(15f)
                horizontalLineTo(5.56f)
                curveTo(4.7f, 15f, 4f, 14.3f, 4f, 13.44f)
                verticalLineToRelative(-2.21f)
                arcTo(2.12f, 2.12f, 0f, true, true, 6.05f, 8.3f)
                curveTo(6.5f, 8.11f, 7f, 8f, 7.52f, 8f)
                horizontalLineToRelative(3.28f)
                curveToRelative(0.47f, 0f, 0.92f, 0.1f, 1.33f, 0.26f)
                lineToRelative(0.08f, -0.13f)
                curveToRelative(0.11f, -0.19f, 0.23f, -0.4f, 0.38f, -0.55f)
                lineToRelative(-1.55f, -1.56f)
                arcToRelative(1.16f, 1.16f, 0f, true, true, 1.64f, -1.64f)
                close()
            }
        }.build()
        return _AnimalRabbit20!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit20: ImageVector? = null
