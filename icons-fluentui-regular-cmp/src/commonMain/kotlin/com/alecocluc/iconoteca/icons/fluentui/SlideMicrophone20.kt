package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideMicrophone20: ImageVector
    get() {
        if (_SlideMicrophone20 != null) {
            return _SlideMicrophone20!!
        }
        _SlideMicrophone20 = ImageVector.Builder(
            name = "SlideMicrophone20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 13.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(4f, 4f, 0f, false, true, -3.5f, 3.97f)
                verticalLineToRelative(0.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.53f)
                arcTo(4f, 4f, 0f, false, true, 11f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-3f, -9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.89f, -0.39f, -1.68f, -1f, -2.23f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.6f)
                curveToRelative(0.07f, 0.35f, 0.18f, 0.68f, 0.32f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-0.5f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(6f)
                close()
                moveTo(9.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _SlideMicrophone20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMicrophone20: ImageVector? = null
