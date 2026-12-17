package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pentagon32: ImageVector
    get() {
        if (_Pentagon32 != null) {
            return _Pentagon32!!
        }
        _Pentagon32 = ImageVector.Builder(
            name = "Pentagon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.09f, 2.6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.82f, 0f)
                lineToRelative(10.24f, 7.44f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 1.18f, 3.64f)
                lineToRelative(-3.9f, 12.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.1f, 2.24f)
                horizontalLineTo(9.67f)
                curveToRelative(-1.4f, 0f, -2.66f, -0.9f, -3.1f, -2.24f)
                lineToRelative(-3.9f, -12.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 1.18f, -3.64f)
                lineTo(14.09f, 2.6f)
                close()
                moveToRelative(2.64f, 1.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.46f, 0f)
                lineTo(5.02f, 11.66f)
                curveToRelative(-0.43f, 0.32f, -0.62f, 0.88f, -0.45f, 1.4f)
                lineTo(8.48f, 25.1f)
                curveToRelative(0.17f, 0.51f, 0.65f, 0.86f, 1.19f, 0.86f)
                horizontalLineToRelative(12.66f)
                curveToRelative(0.54f, 0f, 1.02f, -0.35f, 1.19f, -0.86f)
                lineToRelative(3.91f, -12.04f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.45f, -1.4f)
                lineTo(16.73f, 4.22f)
                close()
            }
        }.build()
        return _Pentagon32!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon32: ImageVector? = null
