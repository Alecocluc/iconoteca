package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Megaphone16: ImageVector
    get() {
        if (_Megaphone16 != null) {
            return _Megaphone16!!
        }
        _Megaphone16 = ImageVector.Builder(
            name = "Megaphone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3.5f)
                curveToRelative(0f, -1.02f, -1f, -1.75f, -1.98f, -1.42f)
                lineToRelative(-11f, 3.72f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 7.22f)
                verticalLineToRelative(1.56f)
                curveToRelative(0f, 0.65f, 0.4f, 1.22f, 1.02f, 1.42f)
                lineToRelative(1.98f, 0.68f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 5.87f, 0.87f)
                lineToRelative(3.15f, 1.07f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15f, 12.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(-1.66f, -0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0.47f)
                verticalLineToRelative(9.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.48f)
                lineToRelative(-11f, -3.73f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 8.78f)
                verticalLineTo(7.22f)
                curveToRelative(0f, -0.22f, 0.14f, -0.4f, 0.34f, -0.48f)
                lineToRelative(11f, -3.71f)
                close()
                moveToRelative(-4.42f, 9.52f)
                arcTo(2f, 2f, 0f, false, true, 5f, 12f)
                verticalLineToRelative(-0.78f)
                lineToRelative(3.92f, 1.33f)
                close()
            }
        }.build()
        return _Megaphone16!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone16: ImageVector? = null
