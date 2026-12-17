package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbitOff32: ImageVector
    get() {
        if (_AnimalRabbitOff32 != null) {
            return _AnimalRabbitOff32!!
        }
        _AnimalRabbitOff32 = ImageVector.Builder(
            name = "AnimalRabbitOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.58f, 24.99f)
                lineToRelative(4.71f, 4.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(9f, 10.4f)
                arcTo(4.98f, 4.98f, 0f, false, false, 2f, 15f)
                arcToRelative(5f, 5f, 0f, false, false, 4f, 4.9f)
                verticalLineTo(22f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineTo(27f)
                horizontalLineToRelative(2.1f)
                arcToRelative(4f, 4f, 0f, false, false, 3.48f, -2.01f)
                close()
                moveTo(30f, 17f)
                arcToRelative(6f, 6f, 0f, false, true, -3.86f, 5.6f)
                lineTo(15.54f, 12f)
                horizontalLineToRelative(2.06f)
                curveToRelative(0.13f, -0.27f, 0.3f, -0.52f, 0.47f, -0.76f)
                lineToRelative(-1.9f, -2.35f)
                arcToRelative(3f, 3f, 0f, false, true, 4.49f, -3.97f)
                lineToRelative(7.17f, 7.46f)
                arcTo(5.99f, 5.99f, 0f, false, true, 30f, 17f)
                close()
            }
        }.build()
        return _AnimalRabbitOff32!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbitOff32: ImageVector? = null
