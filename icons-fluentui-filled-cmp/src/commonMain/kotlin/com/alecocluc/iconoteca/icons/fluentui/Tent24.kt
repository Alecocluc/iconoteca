package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tent24: ImageVector
    get() {
        if (_Tent24 != null) {
            return _Tent24!!
        }
        _Tent24 = ImageVector.Builder(
            name = "Tent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.26f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, 0.02f)
                lineToRelative(-1.7f, 1.7f)
                arcToRelative(19.93f, 19.93f, 0f, false, true, -3.84f, 3f)
                curveToRelative(-0.4f, 0.23f, -0.66f, 0.63f, -0.72f, 1.09f)
                lineTo(3.6f, 17.5f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.85f)
                lineToRelative(-1.35f, -9.45f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -0.8f, -1.15f)
                arcToRelative(20.82f, 20.82f, 0f, false, true, -4.23f, -3.06f)
                lineTo(12.26f, 2.2f)
                close()
                moveToRelative(1.84f, 12.92f)
                arcToRelative(18.4f, 18.4f, 0f, false, false, 1.65f, 2.38f)
                horizontalLineTo(8.28f)
                curveToRelative(0.54f, -0.66f, 1.18f, -1.52f, 1.64f, -2.4f)
                arcToRelative(43.26f, 43.26f, 0f, false, false, 2.06f, -5.02f)
                lineToRelative(0.19f, 0.53f)
                arcToRelative(32.4f, 32.4f, 0f, false, false, 1.93f, 4.5f)
                close()
            }
        }.build()
        return _Tent24!!
    }

@Suppress("ObjectPropertyName")
private var _Tent24: ImageVector? = null
