package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalCat16: ImageVector
    get() {
        if (_AnimalCat16 != null) {
            return _AnimalCat16!!
        }
        _AnimalCat16 = ImageVector.Builder(
            name = "AnimalCat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.66f, 15f)
                horizontalLineTo(3.63f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -1.93f, -4.44f)
                lineToRelative(0.8f, -0.86f)
                arcToRelative(2.18f, 2.18f, 0f, false, false, -0.05f, -3.02f)
                lineToRelative(-0.79f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, -0.7f)
                lineToRelative(0.78f, 0.78f)
                arcToRelative(3.18f, 3.18f, 0f, false, true, 0.08f, 4.41f)
                lineToRelative(-0.8f, 0.86f)
                arcTo(1.64f, 1.64f, 0f, false, false, 3.64f, 14f)
                horizontalLineToRelative(0.5f)
                arcToRelative(16.68f, 16.68f, 0f, false, true, 0.36f, -3.57f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, 1.33f, -2.92f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 2.54f, -1.39f)
                verticalLineTo(3.2f)
                curveToRelative(0f, -1.21f, 0.98f, -2.19f, 2.19f, -2.19f)
                curveToRelative(0.5f, 0f, 0.92f, 0.41f, 0.92f, 0.92f)
                verticalLineToRelative(0.49f)
                horizontalLineToRelative(1.18f)
                curveToRelative(0.66f, 0f, 1.27f, 0.34f, 1.62f, 0.9f)
                lineToRelative(0.43f, 0.7f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.47f, 2.9f)
                verticalLineToRelative(6.54f)
                curveToRelative(0f, 0.85f, -0.7f, 1.55f, -1.56f, 1.55f)
                horizontalLineToRelative(-0.55f)
                verticalLineToRelative(-1.55f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -2.6f, -2.61f)
                horizontalLineToRelative(-0.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.88f)
                curveToRelative(0.89f, 0f, 1.61f, 0.72f, 1.61f, 1.6f)
                verticalLineTo(15f)
                horizontalLineTo(4.66f)
                close()
            }
        }.build()
        return _AnimalCat16!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalCat16: ImageVector? = null
