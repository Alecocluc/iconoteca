package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbit16: ImageVector
    get() {
        if (_AnimalRabbit16 != null) {
            return _AnimalRabbit16!!
        }
        _AnimalRabbit16 = ImageVector.Builder(
            name = "AnimalRabbit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.2f, 4f)
                lineTo(13.4f, 7.2f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -1.96f, 3.51f)
                verticalLineToRelative(0.12f)
                curveToRelative(0f, 0.65f, -0.53f, 1.18f, -1.18f, 1.18f)
                horizontalLineTo(8.06f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.8f, -0.64f, -1.5f, -1.56f, -1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.37f, 0f, 0.56f, 0.25f, 0.56f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(4.17f)
                curveTo(3.53f, 12f, 3f, 11.47f, 3f, 10.82f)
                verticalLineTo(9.2f)
                arcTo(1.78f, 1.78f, 0f, true, true, 5.43f, 7f)
                lineTo(5.67f, 7f)
                horizontalLineTo(8.8f)
                curveToRelative(0.35f, 0f, 0.7f, 0.06f, 1f, 0.18f)
                curveToRelative(0.04f, -0.06f, 0.08f, -0.18f, 0.12f, -0.3f)
                curveToRelative(0.06f, -0.19f, 0.12f, -0.39f, 0.2f, -0.47f)
                lineTo(8.98f, 5.24f)
                arcTo(0.87f, 0.87f, 0f, false, true, 10.2f, 4f)
                close()
            }
        }.build()
        return _AnimalRabbit16!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit16: ImageVector? = null
