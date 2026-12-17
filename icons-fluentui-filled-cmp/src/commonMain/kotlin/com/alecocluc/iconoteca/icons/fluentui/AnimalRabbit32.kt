package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbit32: ImageVector
    get() {
        if (_AnimalRabbit32 != null) {
            return _AnimalRabbit32!!
        }
        _AnimalRabbit32 = ImageVector.Builder(
            name = "AnimalRabbit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.34f, 4.92f)
                arcToRelative(3f, 3f, 0f, false, true, 4.32f, 0f)
                lineToRelative(7.17f, 7.46f)
                arcTo(5.99f, 5.99f, 0f, false, true, 24.11f, 23f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(27f)
                horizontalLineToRelative(-5f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-2.1f)
                arcToRelative(5f, 5f, 0f, true, true, 5f, -7.9f)
                horizontalLineToRelative(6.6f)
                curveToRelative(0.14f, -0.26f, 0.3f, -0.52f, 0.47f, -0.76f)
                lineToRelative(-1.9f, -2.35f)
                arcToRelative(3f, 3f, 0f, false, true, 0.17f, -3.97f)
                close()
            }
        }.build()
        return _AnimalRabbit32!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit32: ImageVector? = null
