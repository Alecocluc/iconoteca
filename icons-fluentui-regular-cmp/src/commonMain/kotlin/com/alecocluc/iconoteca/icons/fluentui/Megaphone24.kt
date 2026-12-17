package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Megaphone24: ImageVector
    get() {
        if (_Megaphone24 != null) {
            return _Megaphone24!!
        }
        _Megaphone24 = ImageVector.Builder(
            name = "Megaphone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.9f, 5.62f)
                curveToRelative(0.07f, 0.21f, 0.1f, 0.43f, 0.1f, 0.64f)
                verticalLineToRelative(11.48f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.9f, 2.16f)
                lineToRelative(-5.5f, -1.64f)
                arcTo(4f, 4f, 0f, false, true, 6f, 16.7f)
                verticalLineTo(16f)
                lineToRelative(-2.4f, -0.71f)
                arcTo(2.25f, 2.25f, 0f, false, true, 2f, 13.13f)
                verticalLineToRelative(-2.26f)
                curveToRelative(0f, -1f, 0.65f, -1.87f, 1.6f, -2.16f)
                lineToRelative(15.5f, -4.6f)
                curveToRelative(1.2f, -0.36f, 2.45f, 0.32f, 2.8f, 1.51f)
                close()
                moveTo(7.5f, 16.44f)
                verticalLineToRelative(0.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.62f, 1.32f)
                lineTo(7.5f, 16.44f)
                close()
                moveToRelative(12.04f, -10.9f)
                lineToRelative(-15.5f, 4.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.54f, 0.72f)
                verticalLineToRelative(2.26f)
                curveToRelative(0f, 0.33f, 0.22f, 0.63f, 0.54f, 0.72f)
                lineToRelative(15.5f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.96f, -0.71f)
                verticalLineTo(6.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, -0.72f)
                close()
            }
        }.build()
        return _Megaphone24!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone24: ImageVector? = null
