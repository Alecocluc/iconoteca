package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbit28: ImageVector
    get() {
        if (_AnimalRabbit28 != null) {
            return _AnimalRabbit28!!
        }
        _AnimalRabbit28 = ImageVector.Builder(
            name = "AnimalRabbit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.18f, 5.55f)
                lineToRelative(6.56f, 6.56f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -4.04f, 7.23f)
                verticalLineToRelative(0.25f)
                arcTo(2.42f, 2.42f, 0f, false, true, 18.3f, 22f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(-0.83f)
                arcTo(3.17f, 3.17f, 0f, false, false, 12.34f, 18f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.6f)
                curveToRelative(0.91f, 0f, 1.66f, 0.75f, 1.66f, 1.67f)
                verticalLineTo(22f)
                horizontalLineTo(7.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 5f, 19.6f)
                verticalLineToRelative(-3.15f)
                curveToRelative(0f, -0.24f, 0.01f, -0.47f, 0.04f, -0.7f)
                lineToRelative(-0.17f, 0.01f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 2.68f, -3.93f)
                arcToRelative(5.39f, 5.39f, 0f, false, true, 2.87f, -0.82f)
                horizontalLineToRelative(4.85f)
                curveToRelative(0.73f, 0f, 1.42f, 0.14f, 2.06f, 0.4f)
                curveToRelative(0.2f, -0.33f, 0.43f, -0.61f, 0.72f, -0.9f)
                lineToRelative(-2.4f, -2.4f)
                arcToRelative(1.8f, 1.8f, 0f, true, true, 2.53f, -2.55f)
                close()
            }
        }.build()
        return _AnimalRabbit28!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit28: ImageVector? = null
