package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarProhibited20: ImageVector
    get() {
        if (_StarProhibited20 != null) {
            return _StarProhibited20!!
        }
        _StarProhibited20 = ImageVector.Builder(
            name = "StarProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-0.55f, 0.54f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.96f, 6.26f)
                lineToRelative(-3.05f, 1.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                close()
                moveToRelative(0.9f, 11.6f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.78f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _StarProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _StarProhibited20: ImageVector? = null
