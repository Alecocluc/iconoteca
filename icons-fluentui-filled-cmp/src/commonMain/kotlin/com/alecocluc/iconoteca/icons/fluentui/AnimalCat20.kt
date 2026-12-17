package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalCat20: ImageVector
    get() {
        if (_AnimalCat20 != null) {
            return _AnimalCat20!!
        }
        _AnimalCat20 = ImageVector.Builder(
            name = "AnimalCat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.97f, 18f)
                horizontalLineTo(13f)
                verticalLineToRelative(-1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.47f, 0f, 0.9f, -0.2f, 1.21f, -0.5f)
                horizontalLineToRelative(0.04f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0.29f, -0.3f, 0.47f, -0.72f, 0.47f, -1.18f)
                verticalLineToRelative(-7.6f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, 1.7f, -3.24f)
                lineToRelative(-0.5f, -0.81f)
                curveToRelative(-0.38f, -0.63f, -1.06f, -1f, -1.8f, -1f)
                horizontalLineToRelative(-1.43f)
                verticalLineToRelative(-0.64f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.99f, -0.99f)
                arcToRelative(2.45f, 2.45f, 0f, false, false, -2.44f, 2.45f)
                verticalLineTo(7.9f)
                arcToRelative(4.28f, 4.28f, 0f, false, false, -2.95f, 1.58f)
                arcToRelative(6.69f, 6.69f, 0f, false, false, -1.04f, 1.8f)
                curveToRelative(-0.23f, 0.46f, -0.39f, 0.96f, -0.47f, 1.49f)
                lineToRelative(-0.01f, 0.06f)
                arcTo(17.04f, 17.04f, 0f, false, false, 5.63f, 17f)
                horizontalLineToRelative(-0.66f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, -1.44f, -3.32f)
                lineToRelative(0.92f, -0.98f)
                arcToRelative(3.59f, 3.59f, 0f, false, false, -0.09f, -4.99f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(2.59f, 2.59f, 0f, false, true, 0.06f, 3.6f)
                lineToRelative(-0.92f, 1f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4.97f, 18f)
                close()
            }
        }.build()
        return _AnimalCat20!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalCat20: ImageVector? = null
