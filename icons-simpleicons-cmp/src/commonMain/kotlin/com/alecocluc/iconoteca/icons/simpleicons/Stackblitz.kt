package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stackblitz: ImageVector
    get() {
        if (_Stackblitz != null) {
            return _Stackblitz!!
        }
        _Stackblitz = ImageVector.Builder(
            name = "Stackblitz",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.797f, 14.182f)
                horizontalLineTo(3.635f)
                lineTo(16.728f, 0f)
                lineToRelative(-3.525f, 9.818f)
                horizontalLineToRelative(7.162f)
                lineTo(7.272f, 24f)
                lineToRelative(3.524f, -9.818f)
                close()
            }
        }.build()
        return _Stackblitz!!
    }

@Suppress("ObjectPropertyName")
private var _Stackblitz: ImageVector? = null
