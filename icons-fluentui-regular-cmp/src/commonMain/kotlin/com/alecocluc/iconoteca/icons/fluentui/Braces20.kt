package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Braces20: ImageVector
    get() {
        if (_Braces20 != null) {
            return _Braces20!!
        }
        _Braces20 = ImageVector.Builder(
            name = "Braces20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 5.5f)
                verticalLineToRelative(2.88f)
                curveToRelative(0f, 0.5f, -0.28f, 0.95f, -0.72f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.9f)
                curveToRelative(0.44f, 0.22f, 0.72f, 0.68f, 0.72f, 1.17f)
                verticalLineToRelative(2.88f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 14.5f)
                verticalLineToRelative(-2.88f)
                curveToRelative(0f, -0.62f, -0.24f, -1.2f, -0.66f, -1.62f)
                curveToRelative(0.42f, -0.42f, 0.66f, -1f, 0.66f, -1.62f)
                verticalLineTo(5.5f)
                curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(7f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 5.5f)
                verticalLineToRelative(2.88f)
                curveToRelative(0f, 0.5f, 0.28f, 0.95f, 0.72f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, -0.72f, 1.17f)
                verticalLineToRelative(2.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.88f)
                curveToRelative(0f, -0.62f, 0.24f, -1.2f, 0.66f, -1.62f)
                arcTo(2.3f, 2.3f, 0f, false, true, 15f, 8.38f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Braces20!!
    }

@Suppress("ObjectPropertyName")
private var _Braces20: ImageVector? = null
