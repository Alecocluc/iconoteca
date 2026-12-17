package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAdd24: ImageVector
    get() {
        if (_ImageAdd24 != null) {
            return _ImageAdd24!!
        }
        _ImageAdd24 = ImageVector.Builder(
            name = "ImageAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(7f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-0.5f, 6f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.48f, -10f)
                horizontalLineToRelative(5.77f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.63f, -0.18f, 1.21f, -0.49f, 1.7f)
                lineToRelative(-6.93f, -6.8f)
                lineToRelative(-0.13f, -0.12f)
                curveToRelative(-0.83f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineToRelative(-0.13f, 0.12f)
                lineToRelative(-6.93f, 6.8f)
                curveToRelative(-0.31f, -0.49f, -0.49f, -1.07f, -0.49f, -1.7f)
                verticalLineToRelative(-5.77f)
                arcTo(6.47f, 6.47f, 0f, false, false, 6.5f, 13f)
                close()
                moveToRelative(8.75f, -2.25f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-3.7f, 2.9f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-6.92f, 6.8f)
                curveToRelative(0.5f, 0.3f, 1.08f, 0.48f, 1.7f, 0.48f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.62f, 0f, 1.2f, -0.18f, 1.7f, -0.48f)
                lineToRelative(-6.92f, -6.8f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.87f, 0f)
                close()
            }
        }.build()
        return _ImageAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAdd24: ImageVector? = null
