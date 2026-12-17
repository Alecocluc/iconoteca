package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondLink32: ImageVector
    get() {
        if (_DiamondLink32 != null) {
            return _DiamondLink32!!
        }
        _DiamondLink32 = ImageVector.Builder(
            name = "DiamondLink32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8.41f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, 7.72f, 18.72f)
                lineToRelative(-0.4f, 0.42f)
                lineToRelative(-1.14f, 1.13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, 0f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                lineToRelative(1.13f, -1.14f)
                curveToRelative(0.83f, -0.83f, 1.75f, -1.5f, 2.74f, -2.01f)
                curveToRelative(-0.18f, 0.83f, -0.28f, 1.69f, -0.3f, 2.54f)
                curveToRelative(-0.35f, 0.26f, -0.7f, 0.56f, -1.02f, 0.89f)
                lineToRelative(-1.14f, 1.13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                lineToRelative(9.5f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(1.14f, -1.14f)
                arcToRelative(9.22f, 9.22f, 0f, false, false, -6.76f, -15.73f)
                curveToRelative(0.19f, -0.7f, 0.47f, -1.36f, 0.84f, -1.99f)
                close()
                moveToRelative(-0.18f, -5.1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(9.5f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.37f)
                lineToRelative(-1.13f, 1.14f)
                curveToRelative(-0.83f, 0.83f, -1.75f, 1.5f, -2.74f, 2.01f)
                curveToRelative(0.18f, -0.83f, 0.28f, -1.68f, 0.3f, -2.53f)
                curveToRelative(0.35f, -0.27f, 0.7f, -0.57f, 1.02f, -0.9f)
                lineToRelative(1.14f, -1.13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-9.5f, -9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineTo(13.1f, 5.87f)
                arcToRelative(9.22f, 9.22f, 0f, false, false, 6.76f, 15.73f)
                arcTo(7.67f, 7.67f, 0f, false, true, 19f, 23.6f)
                arcToRelative(11.22f, 11.22f, 0f, false, true, -7.33f, -19.14f)
                lineToRelative(1.14f, -1.14f)
                close()
            }
        }.build()
        return _DiamondLink32!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink32: ImageVector? = null
