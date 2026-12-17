package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zincsearch: ImageVector
    get() {
        if (_Zincsearch != null) {
            return _Zincsearch!!
        }
        _Zincsearch = ImageVector.Builder(
            name = "Zincsearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.723f, 19.748f)
                lineToRelative(-1.73f, 1.493f)
                horizontalLineTo(0.678f)
                lineTo(0f, 18.77f)
                lineToRelative(10.63f, -9.343f)
                lineToRelative(0.542f, 6.635f)
                horizontalLineToRelative(8.701f)
                arcToRelative(3.649f, 3.649f, 0f, false, true, -1.15f, 3.686f)
                close()
                moveTo(5.277f, 4.252f)
                lineToRelative(1.73f, -1.493f)
                horizontalLineToRelative(16.316f)
                lineTo(24f, 5.23f)
                lineToRelative(-10.63f, 9.343f)
                lineToRelative(-0.542f, -6.635f)
                horizontalLineTo(4.129f)
                arcToRelative(3.648f, 3.648f, 0f, false, true, 1.148f, -3.686f)
                close()
            }
        }.build()
        return _Zincsearch!!
    }

@Suppress("ObjectPropertyName")
private var _Zincsearch: ImageVector? = null
