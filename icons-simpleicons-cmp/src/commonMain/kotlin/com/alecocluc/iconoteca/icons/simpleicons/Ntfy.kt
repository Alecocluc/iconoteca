package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ntfy: ImageVector
    get() {
        if (_Ntfy != null) {
            return _Ntfy!!
        }
        _Ntfy = ImageVector.Builder(
            name = "Ntfy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.597f, 13.693f)
                verticalLineToRelative(2.156f)
                horizontalLineToRelative(6.205f)
                verticalLineToRelative(-2.156f)
                close()
                moveTo(5.183f, 6.549f)
                verticalLineToRelative(2.363f)
                lineToRelative(3.591f, 1.901f)
                lineToRelative(0.023f, 0.01f)
                lineToRelative(-0.023f, 0.009f)
                lineToRelative(-3.591f, 1.901f)
                verticalLineToRelative(2.35f)
                lineToRelative(0.386f, -0.211f)
                lineToRelative(5.456f, -2.969f)
                verticalLineTo(9.729f)
                close()
                moveTo(3.659f, 2.037f)
                curveTo(1.915f, 2.037f, 0.42f, 3.41f, 0.42f, 5.154f)
                verticalLineToRelative(0.002f)
                lineTo(0.438f, 18.73f)
                lineTo(0f, 21.963f)
                lineToRelative(5.956f, -1.583f)
                horizontalLineToRelative(14.806f)
                curveToRelative(1.744f, 0f, 3.238f, -1.374f, 3.238f, -3.118f)
                verticalLineTo(5.154f)
                curveToRelative(0f, -1.744f, -1.493f, -3.116f, -3.237f, -3.117f)
                horizontalLineToRelative(-0.001f)
                close()
                moveToRelative(0f, 2.2f)
                horizontalLineToRelative(17.104f)
                curveToRelative(0.613f, 0.001f, 1.037f, 0.447f, 1.037f, 0.917f)
                verticalLineToRelative(12.108f)
                curveToRelative(0f, 0.47f, -0.424f, 0.916f, -1.038f, 0.916f)
                horizontalLineTo(5.633f)
                lineToRelative(-3.026f, 0.915f)
                lineToRelative(0.031f, -0.179f)
                lineToRelative(-0.017f, -13.76f)
                curveToRelative(0f, -0.47f, 0.424f, -0.917f, 1.038f, -0.917f)
                close()
            }
        }.build()
        return _Ntfy!!
    }

@Suppress("ObjectPropertyName")
private var _Ntfy: ImageVector? = null
