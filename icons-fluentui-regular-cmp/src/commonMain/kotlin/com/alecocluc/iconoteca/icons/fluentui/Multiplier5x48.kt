package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier5x48: ImageVector
    get() {
        if (_Multiplier5x48 != null) {
            return _Multiplier5x48!!
        }
        _Multiplier5x48 = ImageVector.Builder(
            name = "Multiplier5x48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.26f, 15.13f)
                curveToRelative(0.06f, -0.64f, 0.6f, -1.13f, 1.24f, -1.13f)
                horizontalLineToRelative(8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.62f)
                lineToRelative(-0.48f, 4.82f)
                lineToRelative(2.9f, -0.34f)
                arcToRelative(6.66f, 6.66f, 0f, true, true, 0.8f, 13.27f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(7.14f, 7.14f, 0f, false, true, -5.28f, -2.34f)
                lineToRelative(-0.74f, -0.82f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.84f, -1.68f)
                lineToRelative(0.75f, 0.82f)
                arcToRelative(4.64f, 4.64f, 0f, false, false, 3.44f, 1.52f)
                horizontalLineToRelative(0.48f)
                arcToRelative(4.16f, 4.16f, 0f, true, false, -0.5f, -8.29f)
                lineTo(15.9f, 24f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.4f, -1.36f)
                lineToRelative(0.76f, -7.5f)
                close()
                moveToRelative(14.1f, 9.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                lineTo(34f, 27.23f)
                lineToRelative(2.87f, -2.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineTo(35.77f, 29f)
                lineToRelative(2.86f, 2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(34f, 30.77f)
                lineToRelative(-2.87f, 2.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineTo(32.23f, 29f)
                lineToRelative(-2.86f, -2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveTo(10.26f, 34f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Multiplier5x48!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x48: ImageVector? = null
