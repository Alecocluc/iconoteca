package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowWrench16: ImageVector
    get() {
        if (_WindowWrench16 != null) {
            return _WindowWrench16!!
        }
        _WindowWrench16 = ImageVector.Builder(
            name = "WindowWrench16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(1.12f)
                arcToRelative(1.38f, 1.38f, 0f, false, false, -1f, -0.59f)
                arcToRelative(4.53f, 4.53f, 0f, false, false, -0.52f, -0.03f)
                horizontalLineTo(13f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(9.48f)
                curveToRelative(-1f, 0f, -2f, 0.33f, -2.83f, 1f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(-0.23f, 0.3f, -0.38f, 0.65f, -0.45f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(11.24f, 1.86f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.35f, -0.34f)
                arcToRelative(3.51f, 3.51f, 0f, false, false, -3.72f, 4.68f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.13f, 0f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, 4.68f, -3.72f)
                curveToRelative(-0.05f, -0.37f, -0.48f, -0.47f, -0.75f, -0.21f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.13f, -2.13f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, 0.14f, -0.4f)
                close()
            }
        }.build()
        return _WindowWrench16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench16: ImageVector? = null
