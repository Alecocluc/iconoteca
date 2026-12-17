package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScreenSearch20: ImageVector
    get() {
        if (_ScreenSearch20 != null) {
            return _ScreenSearch20!!
        }
        _ScreenSearch20 = ImageVector.Builder(
            name = "ScreenSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineToRelative(-5.13f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(17f, 5.78f, 16.22f, 5f, 15.25f, 5f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 5f, 3f, 5.78f, 3f, 6.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(-0.36f, 0.13f, -0.7f, 0.3f, -1f, 0.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(4.5f, 16f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 14.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ScreenSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenSearch20: ImageVector? = null
