package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Chess24: ImageVector
    get() {
        if (_Chess24 != null) {
            return _Chess24!!
        }
        _Chess24 = ImageVector.Builder(
            name = "Chess24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.45f, 6f)
                horizontalLineToRelative(0.55f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-0.37f)
                curveToRelative(0.38f, 1.8f, 1.5f, 3f, 2.14f, 3.56f)
                curveToRelative(0.42f, 0.36f, 0.73f, 0.92f, 0.73f, 1.55f)
                curveToRelative(0f, 1.04f, -0.85f, 1.89f, -1.89f, 1.89f)
                horizontalLineTo(3.89f)
                arcTo(1.89f, 1.89f, 0f, false, true, 2f, 20.11f)
                curveToRelative(0f, -0.63f, 0.31f, -1.19f, 0.73f, -1.55f)
                arcTo(6.69f, 6.69f, 0f, false, false, 4.87f, 15f)
                horizontalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 7.5f, 6f)
                close()
                moveTo(13f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-0.22f)
                curveToRelative(0.26f, 5.45f, 2.16f, 8.73f, 2.83f, 9.71f)
                curveToRelative(0.23f, 0.35f, 0.39f, 0.78f, 0.39f, 1.25f)
                curveToRelative(0f, 1.13f, -0.91f, 2.04f, -2.04f, 2.04f)
                horizontalLineToRelative(-6.67f)
                curveToRelative(0.44f, -0.5f, 0.71f, -1.17f, 0.71f, -1.89f)
                curveToRelative(0f, -0.97f, -0.48f, -1.78f, -1.07f, -2.3f)
                arcToRelative(6.1f, 6.1f, 0f, false, true, -0.65f, -0.67f)
                curveToRelative(0.8f, -1.65f, 1.76f, -4.37f, 1.94f, -8.14f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _Chess24!!
    }

@Suppress("ObjectPropertyName")
private var _Chess24: ImageVector? = null
