package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Call28: ImageVector
    get() {
        if (_Call28 != null) {
            return _Call28!!
        }
        _Call28 = ImageVector.Builder(
            name = "Call28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.85f, 2.7f)
                lineToRelative(1.94f, -0.58f)
                curveToRelative(1.32f, -0.4f, 2.73f, 0.25f, 3.3f, 1.5f)
                lineToRelative(1.36f, 3.03f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.64f, 3.13f)
                lineToRelative(-2.06f, 1.93f)
                curveToRelative(-0.28f, 0.26f, -0.07f, 1.29f, 0.94f, 3.04f)
                curveToRelative(1.01f, 1.76f, 1.8f, 2.45f, 2.16f, 2.34f)
                lineToRelative(2.7f, -0.82f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.04f, 1.02f)
                lineToRelative(1.93f, 2.67f)
                curveToRelative(0.8f, 1.12f, 0.66f, 2.66f, -0.34f, 3.6f)
                lineToRelative(-1.5f, 1.42f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.67f, 0.86f)
                curveToRelative(-3.12f, -0.95f, -6.02f, -3.8f, -8.72f, -8.48f)
                curveTo(5.58f, 12.67f, 4.56f, 8.72f, 5.27f, 5.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.85f, 2.7f)
                close()
            }
        }.build()
        return _Call28!!
    }

@Suppress("ObjectPropertyName")
private var _Call28: ImageVector? = null
