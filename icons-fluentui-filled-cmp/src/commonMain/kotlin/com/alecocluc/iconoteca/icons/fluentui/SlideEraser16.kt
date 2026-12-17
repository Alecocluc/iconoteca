package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideEraser16: ImageVector
    get() {
        if (_SlideEraser16 != null) {
            return _SlideEraser16!!
        }
        _SlideEraser16 = ImageVector.Builder(
            name = "SlideEraser16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.75f)
                curveTo(1f, 2.78f, 1.78f, 2f, 2.75f, 2f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.32f)
                lineToRelative(-1.4f, -1.41f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.2f, 0f)
                lineToRelative(-3.74f, 3.75f)
                arcTo(2.24f, 2.24f, 0f, false, false, 6f, 12f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 12f, 1f, 11.22f, 1f, 10.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(10.12f, 3.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-2.57f, 2.58f)
                lineToRelative(-3.52f, -3.52f)
                lineToRelative(2.58f, -2.57f)
                close()
                moveToRelative(-3.18f, 3.17f)
                lineToRelative(-0.57f, 0.58f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(0.58f, -0.57f)
                lineToRelative(-3.52f, -3.52f)
                close()
            }
        }.build()
        return _SlideEraser16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideEraser16: ImageVector? = null
