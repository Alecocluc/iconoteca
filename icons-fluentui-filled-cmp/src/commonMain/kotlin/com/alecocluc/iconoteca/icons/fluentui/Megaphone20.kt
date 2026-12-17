package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Megaphone20: ImageVector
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
                moveTo(16.11f, 3.35f)
                arcTo(1.5f, 1.5f, 0f, false, true, 18f, 4.8f)
                verticalLineToRelative(10.31f)
                curveToRelative(0f, 1.03f, -1f, 1.75f, -1.97f, 1.43f)
                lineToRelative(-4.76f, -1.59f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 13.75f)
                verticalLineToRelative(-0.89f)
                lineToRelative(-1.97f, -0.66f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.78f)
                verticalLineTo(8.27f)
                curveToRelative(0f, -0.68f, 0.46f, -1.28f, 1.11f, -1.45f)
                lineToRelative(13f, -3.47f)
                close()
                moveTo(6f, 13.2f)
                verticalLineToRelative(0.56f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.32f, 0.88f)
                lineTo(6f, 13.2f)
                close()
            }
        }.build()
        return _Megaphone20!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone20: ImageVector? = null
