package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier1x32: ImageVector
    get() {
        if (_Multiplier1x32 != null) {
            return _Multiplier1x32!!
        }
        _Multiplier1x32 = ImageVector.Builder(
            name = "Multiplier1x32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 10.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.16f, -0.85f)
                lineToRelative(-0.51f, 0.56f)
                curveToRelative(-0.23f, 0.26f, -0.42f, 0.48f, -0.7f, 0.75f)
                curveToRelative(-0.42f, 0.4f, -1f, 0.86f, -2.02f, 1.47f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.28f, 2.14f)
                curveToRelative(0.66f, -0.4f, 1.18f, -0.75f, 1.61f, -1.08f)
                verticalLineToRelative(8.51f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-11.5f)
                close()
                moveToRelative(4.63f, 6.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(1.36f, 1.37f)
                lineToRelative(-1.36f, 1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(1.37f, -1.36f)
                lineToRelative(1.37f, 1.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-1.36f, -1.37f)
                lineToRelative(1.36f, -1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-1.37f, 1.36f)
                lineToRelative(-1.37f, -1.36f)
                close()
            }
        }.build()
        return _Multiplier1x32!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x32: ImageVector? = null
