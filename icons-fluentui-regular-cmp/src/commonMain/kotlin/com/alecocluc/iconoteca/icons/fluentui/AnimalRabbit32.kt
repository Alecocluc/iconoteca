package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AnimalRabbit32: ImageVector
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
                moveTo(11f, 12f)
                horizontalLineToRelative(6.6f)
                curveToRelative(0.14f, -0.26f, 0.3f, -0.52f, 0.47f, -0.76f)
                lineToRelative(-1.9f, -2.35f)
                arcToRelative(3f, 3f, 0f, false, true, 4.49f, -3.97f)
                lineToRelative(7.17f, 7.46f)
                arcTo(5.99f, 5.99f, 0f, false, true, 24.11f, 23f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(11f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-2.1f)
                arcToRelative(5f, 5f, 0f, true, true, 5f, -7.9f)
                close()
                moveToRelative(8.22f, -5.69f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 1.33f)
                lineToRelative(3f, 3.7f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.87f, 1.35f)
                lineToRelative(-0.24f, 0.67f)
                horizontalLineToRelative(-7.09f)
                arcTo(4f, 4f, 0f, false, false, 8f, 18f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(2.1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.28f)
                lineToRelative(1.18f, 0.22f)
                arcToRelative(4f, 4f, 0f, false, false, 3.24f, -7.04f)
                lineToRelative(-0.05f, -0.04f)
                lineToRelative(-7.25f, -7.55f)
                close()
                moveTo(6f, 17.83f)
                arcToRelative(6f, 6f, 0f, false, true, 3.03f, -5.04f)
                arcTo(3f, 3f, 0f, true, false, 6f, 17.83f)
                close()
            }
        }.build()
        return _AnimalRabbit32!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit32: ImageVector? = null
