package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin28: ImageVector
    get() {
        if (_Pin28 != null) {
            return _Pin28!!
        }
        _Pin28 = ImageVector.Builder(
            name = "Pin28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.8f, 4.38f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.24f, -0.9f)
                lineToRelative(5.48f, 5.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.9f, 5.24f)
                lineToRelative(-5.4f, 2.55f)
                curveToRelative(-0.4f, 0.2f, -0.72f, 0.53f, -0.88f, 0.95f)
                lineToRelative(-1.59f, 4.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.87f, 0.61f)
                lineToRelative(-3.13f, -3.13f)
                lineTo(4.06f, 25f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.06f)
                lineToRelative(5.69f, -5.69f)
                lineToRelative(-3.13f, -3.13f)
                curveToRelative(-0.9f, -0.9f, -0.58f, -2.42f, 0.6f, -2.87f)
                lineToRelative(4.14f, -1.6f)
                curveToRelative(0.42f, -0.15f, 0.76f, -0.47f, 0.95f, -0.88f)
                lineToRelative(2.55f, -5.39f)
                close()
                moveToRelative(4.18f, 0.16f)
                curveToRelative(-0.86f, -0.86f, -2.3f, -0.6f, -2.82f, 0.49f)
                lineToRelative(-2.55f, 5.39f)
                curveToRelative(-0.36f, 0.75f, -1f, 1.34f, -1.77f, 1.64f)
                lineTo(6.7f, 13.65f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.1f, 0.4f)
                lineToRelative(7.33f, 7.33f)
                curveToRelative(0.13f, 0.13f, 0.35f, 0.08f, 0.41f, -0.09f)
                lineToRelative(1.6f, -4.13f)
                curveToRelative(0.3f, -0.77f, 0.88f, -1.4f, 1.63f, -1.77f)
                lineToRelative(5.4f, -2.55f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.48f, -2.82f)
                lineToRelative(-5.48f, -5.48f)
                close()
            }
        }.build()
        return _Pin28!!
    }

@Suppress("ObjectPropertyName")
private var _Pin28: ImageVector? = null
