package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Megaphone28: ImageVector
    get() {
        if (_Megaphone28 != null) {
            return _Megaphone28!!
        }
        _Megaphone28 = ImageVector.Builder(
            name = "Megaphone28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 7.35f)
                curveToRelative(0f, -1.8f, -1.71f, -3.12f, -3.46f, -2.65f)
                lineTo(4.04f, 9.63f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 12.29f)
                verticalLineToRelative(3.42f)
                curveToRelative(0f, 1.25f, 0.84f, 2.34f, 2.05f, 2.66f)
                lineToRelative(2.95f, 0.79f)
                verticalLineToRelative(0.34f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 8.56f, 1.94f)
                lineToRelative(6.98f, 1.86f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 20.65f)
                verticalLineTo(7.35f)
                close()
                moveToRelative(-3.07f, -1.2f)
                curveToRelative(0.8f, -0.22f, 1.57f, 0.38f, 1.57f, 1.2f)
                verticalLineToRelative(13.3f)
                curveToRelative(0f, 0.82f, -0.78f, 1.42f, -1.57f, 1.2f)
                lineToRelative(-18.5f, -4.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.93f, -1.2f)
                verticalLineToRelative(-3.43f)
                curveToRelative(0f, -0.57f, 0.38f, -1.07f, 0.93f, -1.21f)
                lineToRelative(18.5f, -4.93f)
                close()
                moveToRelative(-8.86f, 14.9f)
                arcToRelative(3f, 3f, 0f, false, true, -5.57f, -1.5f)
                lineToRelative(5.57f, 1.5f)
                close()
            }
        }.build()
        return _Megaphone28!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone28: ImageVector? = null
