package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen16: ImageVector
    get() {
        if (_Pen16 != null) {
            return _Pen16!!
        }
        _Pen16 = ImageVector.Builder(
            name = "Pen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.44f, 2.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-7.4f, 7.4f)
                curveToRelative(-0.18f, 0.18f, -0.32f, 0.4f, -0.4f, 0.64f)
                lineToRelative(-0.91f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.63f)
                lineToRelative(2.74f, -0.91f)
                curveToRelative(0.24f, -0.08f, 0.46f, -0.22f, 0.65f, -0.4f)
                lineTo(12f, 6.71f)
                lineToRelative(0.26f, 0.26f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.11f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.12f, -1.11f)
                curveToRelative(0.68f, -0.69f, 0.68f, -1.8f, 0f, -2.48f)
                lineTo(12.71f, 6f)
                lineToRelative(0.73f, -0.73f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveToRelative(-1.78f, 3.07f)
                arcToRelative(0.46f, 0.46f, 0f, false, false, -0.03f, 0.03f)
                lineToRelative(-6.3f, 6.3f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, -0.25f, 0.15f)
                lineToRelative(-1.79f, 0.6f)
                lineToRelative(0.6f, -1.8f)
                curveToRelative(0.03f, -0.09f, 0.08f, -0.18f, 0.16f, -0.25f)
                lineToRelative(7.39f, -7.4f)
                arcToRelative(0.91f, 0.91f, 0f, true, true, 1.3f, 1.3f)
                lineToRelative(-1.08f, 1.07f)
                close()
            }
        }.build()
        return _Pen16!!
    }

@Suppress("ObjectPropertyName")
private var _Pen16: ImageVector? = null
