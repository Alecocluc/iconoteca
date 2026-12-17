package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalRabbit24: ImageVector
    get() {
        if (_AnimalRabbit24 != null) {
            return _AnimalRabbit24!!
        }
        _AnimalRabbit24 = ImageVector.Builder(
            name = "AnimalRabbit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.53f, 5.44f)
                lineToRelative(5.43f, 5.43f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -3.35f, 6f)
                verticalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2.1f)
                verticalLineToRelative(-0.75f)
                lineToRelative(-0.01f, -0.17f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.57f, -2.58f)
                horizontalLineTo(9.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10.87f)
                curveToRelative(0.6f, 0.07f, 1.06f, 0.53f, 1.12f, 1.12f)
                verticalLineTo(19f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.2f, 0.02f, -0.39f, 0.04f, -0.57f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 1.87f, -3.12f)
                arcTo(4.46f, 4.46f, 0f, false, true, 9.5f, 10f)
                horizontalLineToRelative(3.6f)
                curveToRelative(0.6f, 0f, 1.18f, 0.11f, 1.71f, 0.33f)
                curveToRelative(0.16f, -0.28f, 0.36f, -0.54f, 0.6f, -0.78f)
                lineToRelative(-2f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.11f, -2.1f)
                close()
            }
        }.build()
        return _AnimalRabbit24!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalRabbit24: ImageVector? = null
