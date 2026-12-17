package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier5x32: ImageVector
    get() {
        if (_Multiplier5x32 != null) {
            return _Multiplier5x32!!
        }
        _Multiplier5x32 = ImageVector.Builder(
            name = "Multiplier5x32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 9.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.9f)
                horizontalLineToRelative(6.25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5.34f)
                lineToRelative(-0.3f, 3.1f)
                lineToRelative(2.04f, -0.27f)
                arcToRelative(4.73f, 4.73f, 0f, true, true, 0.62f, 9.42f)
                horizontalLineToRelative(-0.53f)
                curveToRelative(-1.46f, 0f, -2.86f, -0.6f, -3.85f, -1.67f)
                lineToRelative(-0.37f, -0.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.46f, -1.36f)
                lineToRelative(0.37f, 0.4f)
                arcTo(3.26f, 3.26f, 0f, false, false, 14f, 21.24f)
                horizontalLineToRelative(0.53f)
                arcToRelative(2.73f, 2.73f, 0f, true, false, -0.36f, -5.44f)
                lineToRelative(-3.28f, 0.43f)
                arcToRelative(1f, 1f, 0f, false, true, -1.13f, -1.08f)
                lineToRelative(0.5f, -5.25f)
                close()
                moveToRelative(10.04f, 6.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(1.79f, 1.79f)
                lineToRelative(1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-1.79f, -1.79f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(1.79f, -1.79f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(7f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Multiplier5x32!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x32: ImageVector? = null
