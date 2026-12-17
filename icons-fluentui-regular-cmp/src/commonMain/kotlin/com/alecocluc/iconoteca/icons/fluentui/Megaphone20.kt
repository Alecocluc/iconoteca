package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Megaphone20: ImageVector
    get() {
        if (_Megaphone20 != null) {
            return _Megaphone20!!
        }
        _Megaphone20 = ImageVector.Builder(
            name = "Megaphone20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.8f)
                curveToRelative(0f, -0.98f, -0.93f, -1.7f, -1.89f, -1.45f)
                lineToRelative(-13f, 3.47f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 8.27f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.65f, 0.41f, 1.23f, 1.03f, 1.43f)
                lineToRelative(1.97f, 0.66f)
                verticalLineToRelative(0.89f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.27f, 1.2f)
                lineToRelative(4.76f, 1.59f)
                arcTo(1.5f, 1.5f, 0f, false, false, 18f, 15.1f)
                verticalLineTo(4.81f)
                close()
                moveToRelative(-7.68f, 9.83f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6f, 13.75f)
                verticalLineToRelative(-0.56f)
                lineToRelative(4.32f, 1.44f)
                close()
                moveToRelative(6.05f, -10.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.48f)
                verticalLineToRelative(10.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.48f)
                lineToRelative(-13f, -4.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.34f, -0.47f)
                verticalLineTo(8.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, -0.48f)
                lineToRelative(13f, -3.47f)
                close()
            }
        }.build()
        return _Megaphone20!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone20: ImageVector? = null
