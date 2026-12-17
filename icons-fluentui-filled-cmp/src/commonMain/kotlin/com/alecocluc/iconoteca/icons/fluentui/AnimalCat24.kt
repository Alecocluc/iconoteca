package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalCat24: ImageVector
    get() {
        if (_AnimalCat24 != null) {
            return _AnimalCat24!!
        }
        _AnimalCat24 = ImageVector.Builder(
            name = "AnimalCat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 22f)
                horizontalLineTo(5.8f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2.78f, -6.39f)
                lineToRelative(1.14f, -1.22f)
                arcToRelative(3.06f, 3.06f, 0f, false, false, -0.08f, -4.25f)
                lineTo(2.97f, 9.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.11f, 1.11f)
                arcToRelative(4.56f, 4.56f, 0f, false, true, 0.11f, 6.34f)
                lineToRelative(-1.13f, 1.21f)
                arcTo(2.3f, 2.3f, 0f, false, false, 5.8f, 20.5f)
                horizontalLineToRelative(0.67f)
                arcTo(23.84f, 23.84f, 0f, false, true, 7f, 15.45f)
                curveToRelative(0.34f, -1.46f, 0.91f, -3f, 1.9f, -4.17f)
                arcToRelative(5.4f, 5.4f, 0f, false, true, 3.6f, -1.99f)
                verticalLineTo(5.15f)
                arcTo(3.15f, 3.15f, 0f, false, true, 15.64f, 2f)
                curveTo(16.4f, 2f, 17f, 2.6f, 17f, 3.35f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.64f)
                curveToRelative(0.95f, 0f, 1.83f, 0.5f, 2.33f, 1.3f)
                lineToRelative(0.62f, 1f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.09f, 4.19f)
                verticalLineToRelative(9.26f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(-2.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 12.74f, 16f)
                horizontalLineTo(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(1.25f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(22f)
                horizontalLineTo(7.25f)
                close()
            }
        }.build()
        return _AnimalCat24!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalCat24: ImageVector? = null
