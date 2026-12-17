package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fire16: ImageVector
    get() {
        if (_Fire16 != null) {
            return _Fire16!!
        }
        _Fire16 = ImageVector.Builder(
            name = "Fire16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.11f, 6.19f)
                lineToRelative(-0.02f, 0.03f)
                arcToRelative(3.08f, 3.08f, 0f, false, false, -0.22f, 0.33f)
                arcToRelative(5.33f, 5.33f, 0f, false, false, -0.74f, 4.06f)
                curveToRelative(0.26f, 1.19f, 0.77f, 2.3f, 1.65f, 3.1f)
                arcTo(5.3f, 5.3f, 0f, false, false, 8.5f, 15f)
                curveToRelative(1.62f, 0f, 2.89f, -0.54f, 3.75f, -1.47f)
                arcTo(5.12f, 5.12f, 0f, false, false, 13.5f, 10f)
                curveToRelative(0f, -0.86f, -0.28f, -1.69f, -0.67f, -2.46f)
                curveToRelative(-0.36f, -0.74f, -0.83f, -1.47f, -1.28f, -2.15f)
                lineToRelative(-0.07f, -0.1f)
                curveToRelative(-0.47f, -0.73f, -0.9f, -1.4f, -1.19f, -2.03f)
                arcTo(2.77f, 2.77f, 0f, false, true, 10f, 1.6f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.5f, 1f)
                curveToRelative(-0.42f, 0f, -1.12f, 0.15f, -1.79f, 0.5f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -1.68f, 1.84f)
                curveToRelative(-0.4f, 1.17f, 0.06f, 2.5f, 0.44f, 3.32f)
                curveToRelative(0.17f, 0.38f, 0.02f, 0.79f, -0.26f, 0.93f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.73f, -0.24f)
                lineToRelative(-0.53f, -1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, -0.1f)
                close()
            }
        }.build()
        return _Fire16!!
    }

@Suppress("ObjectPropertyName")
private var _Fire16: ImageVector? = null
