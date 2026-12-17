package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bytedance: ImageVector
    get() {
        if (_Bytedance != null) {
            return _Bytedance!!
        }
        _Bytedance = ImageVector.Builder(
            name = "Bytedance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.8772f, 1.4685f)
                lineTo(24f, 2.5326f)
                verticalLineToRelative(18.9426f)
                lineToRelative(-4.1228f, 1.0563f)
                verticalLineTo(1.4685f)
                close()
                moveToRelative(-13.3481f, 9.428f)
                lineToRelative(4.115f, 1.0641f)
                verticalLineToRelative(8.9786f)
                lineToRelative(-4.115f, 1.0642f)
                verticalLineToRelative(-11.107f)
                close()
                moveTo(0f, 2.572f)
                lineToRelative(4.115f, 1.0642f)
                verticalLineToRelative(16.7354f)
                lineTo(0f, 21.428f)
                verticalLineTo(2.572f)
                close()
                moveToRelative(17.4553f, 5.6205f)
                verticalLineToRelative(11.107f)
                lineToRelative(-4.1228f, -1.0642f)
                verticalLineTo(9.2568f)
                lineToRelative(4.1228f, -1.0642f)
                close()
            }
        }.build()
        return _Bytedance!!
    }

@Suppress("ObjectPropertyName")
private var _Bytedance: ImageVector? = null
