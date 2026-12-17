package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flash24: ImageVector
    get() {
        if (_Flash24 != null) {
            return _Flash24!!
        }
        _Flash24 = ImageVector.Builder(
            name = "Flash24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.43f, 2.83f)
                curveTo(7.6f, 2.33f, 8.07f, 2f, 8.6f, 2f)
                horizontalLineToRelative(6.46f)
                curveToRelative(0.85f, 0f, 1.45f, 0.84f, 1.18f, 1.65f)
                lineTo(14.8f, 8f)
                horizontalLineToRelative(3.96f)
                curveToRelative(1.1f, 0f, 1.67f, 1.33f, 0.9f, 2.12f)
                lineTo(8.59f, 21.54f)
                curveToRelative(-1.06f, 1.08f, -2.88f, 0.1f, -2.55f, -1.38f)
                lineToRelative(1.27f, -5.66f)
                lineToRelative(-1.56f, -0.01f)
                curveToRelative(-1.21f, 0f, -2.05f, -1.2f, -1.65f, -2.34f)
                lineToRelative(3.33f, -9.32f)
                close()
                moveToRelative(1.35f, 0.67f)
                lineToRelative(-3.26f, 9.16f)
                curveToRelative(-0.06f, 0.16f, 0.06f, 0.33f, 0.23f, 0.33f)
                lineToRelative(2.5f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.73f, 0.91f)
                lineTo(7.51f, 20.5f)
                lineTo(18.16f, 9.5f)
                horizontalLineToRelative(-4.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.71f, -0.99f)
                lineTo(14.7f, 3.5f)
                horizontalLineTo(8.78f)
                close()
            }
        }.build()
        return _Flash24!!
    }

@Suppress("ObjectPropertyName")
private var _Flash24: ImageVector? = null
