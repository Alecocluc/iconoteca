package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation32: ImageVector
    get() {
        if (_HatGraduation32 != null) {
            return _HatGraduation32!!
        }
        _HatGraduation32 = ImageVector.Builder(
            name = "HatGraduation32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.33f, 6.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.66f, 0f)
                lineTo(4.9f, 12.5f)
                lineToRelative(9.78f, 6.12f)
                curveToRelative(0.82f, 0.51f, 1.84f, 0.51f, 2.66f, 0f)
                lineToRelative(9.78f, -6.12f)
                lineToRelative(-9.78f, -6.12f)
                close()
                moveToRelative(-3.72f, -1.7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.78f, 0f)
                lineToRelative(11.14f, 6.97f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.7f)
                lineTo(25f, 16.18f)
                verticalLineToRelative(7.37f)
                arcToRelative(1f, 1f, 0f, false, true, -0.27f, 0.69f)
                arcToRelative(11.97f, 11.97f, 0f, false, true, -17.46f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -0.27f, -0.69f)
                verticalLineToRelative(-7.37f)
                lineToRelative(-3f, -1.87f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.38f, 0.2f, -0.7f, 0.52f, -0.88f)
                lineToRelative(11.1f, -6.94f)
                close()
                moveToRelative(4.78f, 15.64f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.78f, 0f)
                lineTo(9f, 17.43f)
                verticalLineToRelative(5.71f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 14f, 0f)
                verticalLineToRelative(-5.7f)
                lineToRelative(-4.61f, 2.88f)
                close()
            }
        }.build()
        return _HatGraduation32!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation32: ImageVector? = null
