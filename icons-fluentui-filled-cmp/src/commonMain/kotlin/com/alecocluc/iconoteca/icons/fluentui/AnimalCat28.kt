package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalCat28: ImageVector
    get() {
        if (_AnimalCat28 != null) {
            return _AnimalCat28!!
        }
        _AnimalCat28 = ImageVector.Builder(
            name = "AnimalCat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.8f, 26f)
                horizontalLineTo(6.46f)
                arcToRelative(4.46f, 4.46f, 0f, false, true, -3.26f, -7.5f)
                lineToRelative(1.38f, -1.48f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -0.1f, -5.4f)
                lineToRelative(-1.35f, -1.35f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.2f, 9.21f)
                lineToRelative(1.36f, 1.36f)
                arcToRelative(5.38f, 5.38f, 0f, false, true, 0.12f, 7.47f)
                lineTo(4.3f, 19.52f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, 2.17f, 4.98f)
                horizontalLineToRelative(0.98f)
                arcToRelative(28.58f, 28.58f, 0f, false, true, 0.62f, -6.26f)
                curveToRelative(0.41f, -1.77f, 1.1f, -3.6f, 2.28f, -5.01f)
                arcToRelative(6.42f, 6.42f, 0f, false, true, 4.42f, -2.38f)
                verticalLineTo(5.67f)
                arcTo(3.67f, 3.67f, 0f, false, true, 18.43f, 2f)
                curveToRelative(0.82f, 0f, 1.48f, 0.66f, 1.48f, 1.48f)
                verticalLineToRelative(0.95f)
                horizontalLineToRelative(2.15f)
                curveToRelative(1.1f, 0f, 2.12f, 0.57f, 2.7f, 1.5f)
                lineToRelative(0.76f, 1.22f)
                arcToRelative(3.18f, 3.18f, 0f, false, true, -2.57f, 4.86f)
                verticalLineToRelative(11.42f)
                arcTo(2.57f, 2.57f, 0f, false, true, 20.38f, 26f)
                horizontalLineTo(19.3f)
                verticalLineToRelative(-2.57f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -4.4f, -4.4f)
                horizontalLineTo(13.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.51f)
                curveToRelative(1.6f, 0f, 2.9f, 1.3f, 2.9f, 2.9f)
                verticalLineTo(26f)
                close()
            }
        }.build()
        return _AnimalCat28!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalCat28: ImageVector? = null
