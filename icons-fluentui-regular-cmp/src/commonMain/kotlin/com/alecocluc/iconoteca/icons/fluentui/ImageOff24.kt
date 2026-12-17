package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageOff24: ImageVector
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
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.63f, 0f, 1.21f, -0.18f, 1.7f, -0.48f)
                lineToRelative(1.27f, 1.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(7.84f, 9.96f)
                curveToRelative(-0.25f, 0.1f, -0.49f, 0.26f, -0.7f, 0.46f)
                lineToRelative(-5.82f, 5.7f)
                curveToRelative(-0.06f, -0.18f, -0.1f, -0.38f, -0.1f, -0.59f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.2f, 0.04f, -0.4f, 0.1f, -0.59f)
                lineToRelative(6.52f, 6.52f)
                close()
                moveToRelative(8.38f, -5.93f)
                verticalLineToRelative(10.07f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(10.07f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
                moveTo(18.33f, 19.4f)
                curveToRelative(-0.18f, 0.07f, -0.38f, 0.1f, -0.58f, 0.1f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.03f, -0.58f, -0.1f)
                lineToRelative(5.8f, -5.69f)
                lineToRelative(0.09f, -0.07f)
                curveToRelative(0.29f, -0.2f, 0.7f, -0.18f, 0.96f, 0.07f)
                lineToRelative(5.81f, 5.7f)
                close()
                moveTo(15.25f, 6.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _ImageOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff24: ImageVector? = null
