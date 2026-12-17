package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop32: ImageVector
    get() {
        if (_Drop32 != null) {
            return _Drop32!!
        }
        _Drop32 = ImageVector.Builder(
            name = "Drop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 20f)
                curveToRelative(0f, -3.66f, -2.1f, -7.7f, -4.32f, -10.92f)
                arcTo(45.34f, 45.34f, 0f, false, false, 16f, 4.46f)
                arcToRelative(41.55f, 41.55f, 0f, false, false, -3.68f, 4.62f)
                curveTo(10.1f, 12.3f, 8f, 16.34f, 8f, 20f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                curveToRelative(0f, -4.3f, 2.4f, -8.77f, 4.68f, -12.06f)
                arcToRelative(47.32f, 47.32f, 0f, false, true, 4.2f, -5.22f)
                curveTo(15.2f, 2.39f, 15.5f, 2f, 16f, 2f)
                curveToRelative(0.5f, 0f, 0.8f, 0.39f, 1.12f, 0.72f)
                arcToRelative(47.32f, 47.32f, 0f, false, true, 4.2f, 5.22f)
                curveTo(23.6f, 11.23f, 26f, 15.7f, 26f, 20f)
                close()
            }
        }.build()
        return _Drop32!!
    }

@Suppress("ObjectPropertyName")
private var _Drop32: ImageVector? = null
