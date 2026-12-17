package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageOff24: ImageVector
    get() {
        if (_ImageOff24 != null) {
            return _ImageOff24!!
        }
        _ImageOff24 = ImageVector.Builder(
            name = "ImageOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.26f, 1.26f)
                curveToRelative(-0.3f, 0.5f, -0.48f, 1.08f, -0.48f, 1.71f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.63f, 0.18f, 1.21f, 0.48f, 1.7f)
                lineToRelative(6.93f, -6.92f)
                curveToRelative(0.18f, -0.19f, 0.4f, -0.33f, 0.62f, -0.44f)
                lineToRelative(1.49f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, 0f)
                lineToRelative(-6.93f, 6.93f)
                curveToRelative(0.5f, 0.3f, 1.08f, 0.48f, 1.71f, 0.48f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.63f, 0f, 1.21f, -0.18f, 1.7f, -0.48f)
                lineToRelative(1.27f, 1.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(21f, 17.75f)
                verticalLineToRelative(0.07f)
                lineTo(6.18f, 3f)
                horizontalLineToRelative(11.57f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                close()
                moveTo(16.5f, 9.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _ImageOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff24: ImageVector? = null
