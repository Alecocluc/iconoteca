package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduation32: ImageVector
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
                moveTo(18.39f, 4.68f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.78f, 0f)
                lineToRelative(-11.1f, 6.94f)
                arcToRelative(1f, 1f, 0f, false, false, -0.51f, 0.88f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6.7f)
                lineToRelative(9.61f, 6.02f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.78f, 0f)
                lineToRelative(11.14f, -6.97f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.7f)
                lineTo(18.39f, 4.68f)
                close()
                moveToRelative(0.8f, 16.91f)
                lineTo(25f, 17.95f)
                verticalLineToRelative(5.6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.27f, 0.69f)
                arcToRelative(11.97f, 11.97f, 0f, false, true, -17.46f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -0.27f, -0.69f)
                verticalLineToRelative(-5.6f)
                lineToRelative(5.82f, 3.64f)
                arcToRelative(6f, 6f, 0f, false, false, 6.36f, 0f)
                close()
            }
        }.build()
        return _HatGraduation32!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation32: ImageVector? = null
