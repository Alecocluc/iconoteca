package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Julia: ImageVector
    get() {
        if (_Julia != null) {
            return _Julia!!
        }
        _Julia = ImageVector.Builder(
            name = "Julia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.138f, 17.569f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, -11.138f, 0f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, 11.138f, 0f)
                close()
                moveToRelative(6.431f, -11.138f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, -11.138f, 0f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, 11.138f, 0f)
                close()
                moveTo(24f, 17.569f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, -11.138f, 0f)
                arcToRelative(5.569f, 5.569f, 0f, true, true, 11.138f, 0f)
                close()
            }
        }.build()
        return _Julia!!
    }

@Suppress("ObjectPropertyName")
private var _Julia: ImageVector? = null
