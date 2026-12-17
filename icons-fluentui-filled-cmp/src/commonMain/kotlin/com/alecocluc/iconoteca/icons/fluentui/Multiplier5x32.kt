package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier5x32: ImageVector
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
                moveTo(10f, 10.13f)
                curveToRelative(0.07f, -0.64f, 0.6f, -1.13f, 1.25f, -1.13f)
                horizontalLineToRelative(6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-4.87f)
                lineToRelative(-0.23f, 2.3f)
                lineToRelative(1.2f, -0.18f)
                arcToRelative(4.96f, 4.96f, 0f, true, true, 0.69f, 9.88f)
                horizontalLineToRelative(-0.21f)
                arcToRelative(5.17f, 5.17f, 0f, false, true, -3.77f, -1.63f)
                lineToRelative(-0.72f, -0.76f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.82f, -1.72f)
                lineToRelative(0.72f, 0.77f)
                curveToRelative(0.5f, 0.54f, 1.21f, 0.84f, 1.95f, 0.84f)
                horizontalLineToRelative(0.2f)
                arcToRelative(2.46f, 2.46f, 0f, true, false, -0.34f, -4.9f)
                lineToRelative(-2.77f, 0.39f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.41f, -1.36f)
                lineToRelative(0.5f, -5f)
                close()
                moveToRelative(10.37f, 6.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(1.37f, 1.36f)
                lineToRelative(1.37f, -1.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-1.36f, 1.37f)
                lineToRelative(1.36f, 1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-1.37f, -1.36f)
                lineToRelative(-1.37f, 1.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(1.36f, -1.37f)
                lineToRelative(-1.36f, -1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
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
