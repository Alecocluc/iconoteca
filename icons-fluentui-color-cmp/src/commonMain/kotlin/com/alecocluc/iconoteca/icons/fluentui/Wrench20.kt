package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Wrench20: ImageVector
    get() {
        if (_Wrench20 != null) {
            return _Wrench20!!
        }
        _Wrench20 = ImageVector.Builder(
            name = "Wrench20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 1f to Color(0xFF0067BF), start = Offset(8.5f, 3f), end = Offset(11.36f, 18.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.42f, 5.36f)
                lineToRelative(-6.42f, 6.66f)
                arcToRelative(2.36f, 2.36f, 0f, false, false, 3.37f, 3.3f)
                lineToRelative(6.37f, -6.46f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 5.49f, -5.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, -0.24f)
                lineTo(14.5f, 7.79f)
                lineTo(12.2f, 5.5f)
                lineToRelative(2.55f, -2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, -0.84f)
                arcTo(4.51f, 4.51f, 0f, false, false, 13.5f, 2f)
                close()
            }
        }.build()
        return _Wrench20!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench20: ImageVector? = null
