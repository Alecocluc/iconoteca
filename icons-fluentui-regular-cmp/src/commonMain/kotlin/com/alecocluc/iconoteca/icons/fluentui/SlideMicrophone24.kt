package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideMicrophone24: ImageVector
    get() {
        if (_SlideMicrophone24 != null) {
            return _SlideMicrophone24!!
        }
        _SlideMicrophone24 = ImageVector.Builder(
            name = "SlideMicrophone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 16f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4f, 4.69f)
                verticalLineToRelative(0.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.81f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4f, -4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-3.5f, -12f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.25f)
                curveTo(3.56f, 5.5f, 3f, 6.06f, 3f, 6.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8.52f)
                curveToRelative(0.17f, 0.54f, 0.42f, 1.04f, 0.74f, 1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.25f, 4f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(-0.5f, 8f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                close()
                moveToRelative(-6.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _SlideMicrophone24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMicrophone24: ImageVector? = null
