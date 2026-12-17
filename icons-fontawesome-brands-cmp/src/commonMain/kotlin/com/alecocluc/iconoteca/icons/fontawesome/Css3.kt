package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Css3: ImageVector
    get() {
        if (_Css3 != null) {
            return _Css3!!
        }
        _Css3 = ImageVector.Builder(
            name = "Css3",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 32f)
                lineToRelative(-64f, 368f)
                lineToRelative(-223.3f, 80f)
                lineToRelative(-192.7f, -80f)
                lineToRelative(19.6f, -94.8f)
                lineToRelative(82f, 0f)
                lineToRelative(-8f, 40.6f)
                lineToRelative(116.4f, 44.4f)
                lineToRelative(134.1f, -44.4f)
                lineToRelative(18.8f, -97.1f)
                lineToRelative(-333.4f, 0f)
                lineToRelative(16f, -82f)
                lineToRelative(333.7f, 0f)
                lineToRelative(10.5f, -52.7f)
                lineToRelative(-333.4f, 0f)
                lineToRelative(16.3f, -82f)
                lineToRelative(407.4f, 0f)
                close()
            }
        }.build()
        return _Css3!!
    }

@Suppress("ObjectPropertyName")
private var _Css3: ImageVector? = null
