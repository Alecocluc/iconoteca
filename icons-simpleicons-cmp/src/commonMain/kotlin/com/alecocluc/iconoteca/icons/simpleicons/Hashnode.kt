package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hashnode: ImageVector
    get() {
        if (_Hashnode != null) {
            return _Hashnode!!
        }
        _Hashnode = ImageVector.Builder(
            name = "Hashnode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.351f, 8.019f)
                lineToRelative(-6.37f, -6.37f)
                arcToRelative(5.63f, 5.63f, 0f, false, false, -7.962f, 0f)
                lineToRelative(-6.37f, 6.37f)
                arcToRelative(5.63f, 5.63f, 0f, false, false, 0f, 7.962f)
                lineToRelative(6.37f, 6.37f)
                arcToRelative(5.63f, 5.63f, 0f, false, false, 7.962f, 0f)
                lineToRelative(6.37f, -6.37f)
                arcToRelative(5.63f, 5.63f, 0f, false, false, 0f, -7.962f)
                close()
                moveTo(12f, 15.953f)
                arcToRelative(3.953f, 3.953f, 0f, true, true, 0f, -7.906f)
                arcToRelative(3.953f, 3.953f, 0f, false, true, 0f, 7.906f)
                close()
            }
        }.build()
        return _Hashnode!!
    }

@Suppress("ObjectPropertyName")
private var _Hashnode: ImageVector? = null
