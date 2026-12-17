package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOff28: ImageVector
    get() {
        if (_StarOff28 != null) {
            return _StarOff28!!
        }
        _StarOff28 = ImageVector.Builder(
            name = "StarOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.28f, 2.22f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-3.32f, -3.32f)
                lineToRelative(0.09f, 0.49f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(-5.38f, 2.83f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.52f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.47f)
                lineToRelative(4.53f, -0.66f)
                lineToRelative(-6.3f, -6.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
                moveToRelative(16.29f, 18.4f)
                lineTo(9.84f, 10.9f)
                lineToRelative(-5.53f, 0.8f)
                lineToRelative(4.3f, 4.2f)
                curveToRelative(0.34f, 0.33f, 0.5f, 0.81f, 0.41f, 1.28f)
                lineTo(8.01f, 23.1f)
                lineToRelative(5.31f, -2.8f)
                curveToRelative(0.43f, -0.22f, 0.93f, -0.22f, 1.35f, 0f)
                lineTo(20f, 23.1f)
                lineToRelative(-0.42f, -2.47f)
                close()
                moveTo(10.85f, 7.67f)
                lineToRelative(1.12f, 1.12f)
                lineTo(14f, 4.66f)
                lineToRelative(2.66f, 5.39f)
                curveToRelative(0.2f, 0.43f, 0.62f, 0.72f, 1.09f, 0.8f)
                lineToRelative(5.94f, 0.86f)
                lineToRelative(-4.3f, 4.19f)
                lineToRelative(-0.15f, 0.16f)
                lineToRelative(1.28f, 1.28f)
                lineToRelative(-0.06f, -0.39f)
                lineToRelative(4.35f, -4.24f)
                curveToRelative(0.86f, -0.84f, 0.39f, -2.3f, -0.8f, -2.47f)
                lineToRelative(-6.02f, -0.88f)
                lineToRelative(-2.69f, -5.45f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-1.85f, 3.75f)
                close()
            }
        }.build()
        return _StarOff28!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff28: ImageVector? = null
