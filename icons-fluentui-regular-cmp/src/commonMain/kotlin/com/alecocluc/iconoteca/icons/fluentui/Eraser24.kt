package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eraser24: ImageVector
    get() {
        if (_Eraser24 != null) {
            return _Eraser24!!
        }
        _Eraser24 = ImageVector.Builder(
            name = "Eraser24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.87f, 2.67f)
                lineToRelative(4.97f, 4.97f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-8.68f, 8.68f)
                horizontalLineToRelative(6.1f)
                curveToRelative(0.37f, 0f, 0.69f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(9.83f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -1.71f, -0.65f)
                lineToRelative(-4.97f, -4.97f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(9.53f, -9.53f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                close()
                moveToRelative(-10.16f, 9.1f)
                lineToRelative(-1.49f, 1.49f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.76f, 0f, 1.06f)
                lineToRelative(4.97f, 4.96f)
                curveToRelative(0.15f, 0.15f, 0.34f, 0.22f, 0.53f, 0.22f)
                horizontalLineToRelative(0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.46f, -0.22f)
                lineToRelative(1.49f, -1.48f)
                lineToRelative(-6.03f, -6.03f)
                close()
                moveToRelative(8.04f, -8.04f)
                lineTo(6.77f, 10.7f)
                lineToRelative(6.03f, 6.03f)
                lineToRelative(6.98f, -6.98f)
                curveToRelative(0.29f, -0.3f, 0.29f, -0.77f, 0f, -1.06f)
                lineTo(14.8f, 3.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _Eraser24!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser24: ImageVector? = null
