package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clipboard24: ImageVector
    get() {
        if (_Clipboard24 != null) {
            return _Clipboard24!!
        }
        _Clipboard24 = ImageVector.Builder(
            name = "Clipboard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.38f, 5.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(-0.4f, 0.6f, -1.09f, 1f, -1.87f, 1f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.78f, 0f, -1.47f, -0.4f, -1.87f, -1f)
                close()
                moveToRelative(7.6f, -1.5f)
                horizontalLineToRelative(1.77f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.12f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.88f, 2.24f, 2f)
                close()
                moveToRelative(-6.48f, 0.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _Clipboard24!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard24: ImageVector? = null
