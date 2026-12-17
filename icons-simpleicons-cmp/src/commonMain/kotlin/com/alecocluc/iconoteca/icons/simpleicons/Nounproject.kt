package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nounproject: ImageVector
    get() {
        if (_Nounproject != null) {
            return _Nounproject!!
        }
        _Nounproject = ImageVector.Builder(
            name = "Nounproject",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.672f, 8.846f)
                horizontalLineTo(24f)
                verticalLineToRelative(6.327f)
                horizontalLineToRelative(-6.328f)
                close()
                moveTo(6.328f, 11.99f)
                arcToRelative(3.164f, 3.164f, 0f, false, true, -3.164f, 3.163f)
                arcTo(3.164f, 3.164f, 0f, false, true, 0f, 11.991f)
                arcToRelative(3.164f, 3.164f, 0f, false, true, 3.164f, -3.164f)
                arcToRelative(3.164f, 3.164f, 0f, false, true, 3.164f, 3.164f)
                moveToRelative(5.504f, 1.142f)
                lineToRelative(2.04f, 2.021f)
                lineToRelative(1.142f, -1.16f)
                lineToRelative(-2.022f, -2.003f)
                lineToRelative(2.022f, -2.003f)
                lineToRelative(-1.142f, -1.142f)
                lineToRelative(-2.04f, 2.003f)
                lineTo(9.81f, 8.846f)
                lineTo(8.649f, 9.988f)
                lineToRelative(2.022f, 2.003f)
                lineToRelative(-2.022f, 2.003f)
                lineToRelative(1.16f, 1.16f)
                close()
            }
        }.build()
        return _Nounproject!!
    }

@Suppress("ObjectPropertyName")
private var _Nounproject: ImageVector? = null
