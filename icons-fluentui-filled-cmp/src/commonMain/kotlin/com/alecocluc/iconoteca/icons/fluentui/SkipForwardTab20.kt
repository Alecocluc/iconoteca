package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SkipForwardTab20: ImageVector
    get() {
        if (_SkipForwardTab20 != null) {
            return _SkipForwardTab20!!
        }
        _SkipForwardTab20 = ImageVector.Builder(
            name = "SkipForwardTab20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.09f, 7.97f)
                curveTo(4.2f, 6.57f, 6.07f, 4.89f, 8.35f, 4.4f)
                curveToRelative(1.9f, -0.42f, 4.25f, -0.04f, 6.86f, 2.35f)
                horizontalLineTo(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineTo(17f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.17f)
                curveToRelative(-2.92f, -2.68f, -5.75f, -3.28f, -8.22f, -2.74f)
                curveToRelative(-2.76f, 0.6f, -4.9f, 2.58f, -6.12f, 4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.18f, 0.94f)
                close()
                moveToRelative(3.41f, 2.78f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.25f, 1.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(7f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _SkipForwardTab20!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardTab20: ImageVector? = null
