package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageArrowForward24: ImageVector
    get() {
        if (_ImageArrowForward24 != null) {
            return _ImageArrowForward24!!
        }
        _ImageArrowForward24 = ImageVector.Builder(
            name = "ImageArrowForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveToRelative(6.65f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(8.29f, 6f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 6f, 4f, 7f, 4f, 8.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveTo(3f, 6.45f, 4.46f, 5f, 6.25f, 5f)
                horizontalLineToRelative(2.04f)
                lineToRelative(-0.64f, -0.65f)
                close()
                moveToRelative(8.1f, 3.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(13f, 6.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -10f, 5.48f)
                verticalLineToRelative(5.77f)
                curveToRelative(0f, 0.63f, 0.18f, 1.21f, 0.49f, 1.7f)
                lineToRelative(6.93f, -6.8f)
                lineToRelative(0.14f, -0.13f)
                curveToRelative(0.83f, -0.7f, 2.05f, -0.7f, 2.89f, 0.01f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(6.93f, 6.8f)
                curveToRelative(0.31f, -0.49f, 0.49f, -1.07f, 0.49f, -1.7f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-5.77f)
                arcTo(6.47f, 6.47f, 0f, false, true, 13f, 6.5f)
                close()
                moveToRelative(2.75f, -0.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(-4.28f, 7.72f)
                lineToRelative(0.09f, -0.07f)
                curveToRelative(0.26f, -0.2f, 0.61f, -0.2f, 0.87f, -0.01f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(6.92f, 6.8f)
                curveToRelative(-0.5f, 0.3f, -1.08f, 0.48f, -1.7f, 0.48f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.62f, 0f, -1.2f, -0.18f, -1.7f, -0.48f)
                lineToRelative(6.92f, -6.8f)
                close()
            }
        }.build()
        return _ImageArrowForward24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageArrowForward24: ImageVector? = null
