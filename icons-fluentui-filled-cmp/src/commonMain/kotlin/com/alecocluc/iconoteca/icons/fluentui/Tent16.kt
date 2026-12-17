package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tent16: ImageVector
    get() {
        if (_Tent16 != null) {
            return _Tent16!!
        }
        _Tent16 = ImageVector.Builder(
            name = "Tent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0f)
                arcToRelative(18.24f, 18.24f, 0f, false, true, -4.3f, 3.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, 0.37f)
                lineTo(2.15f, 12f)
                horizontalLineToRelative(-0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.6f)
                lineToRelative(-0.96f, -6.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, -0.37f)
                arcToRelative(18.24f, 18.24f, 0f, false, true, -4.28f, -3.4f)
                close()
                moveTo(5.95f, 12f)
                arcTo(16.5f, 16.5f, 0f, false, false, 8f, 7.66f)
                curveToRelative(0.6f, 1.81f, 1.25f, 3.1f, 2.06f, 4.34f)
                horizontalLineTo(5.94f)
                close()
            }
        }.build()
        return _Tent16!!
    }

@Suppress("ObjectPropertyName")
private var _Tent16: ImageVector? = null
