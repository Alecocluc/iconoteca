package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Paloaltonetworks: ImageVector
    get() {
        if (_Paloaltonetworks != null) {
            return _Paloaltonetworks!!
        }
        _Paloaltonetworks = ImageVector.Builder(
            name = "Paloaltonetworks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.278f, 15.443f)
                lineToRelative(1.705f, 1.705f)
                lineToRelative(-3.426f, 3.426f)
                lineToRelative(-3.427f, -3.426f)
                lineToRelative(8.592f, -8.591f)
                lineToRelative(-1.705f, -1.705f)
                lineToRelative(3.426f, -3.426f)
                lineToRelative(3.427f, 3.426f)
                lineToRelative(-8.592f, 8.591f)
                close()
                moveTo(0f, 12.017f)
                lineToRelative(3.426f, 3.426f)
                lineToRelative(8.591f, -8.59f)
                lineToRelative(-3.426f, -3.427f)
                lineTo(0f, 12.017f)
                close()
                moveToRelative(11.983f, 5.13f)
                lineToRelative(3.426f, 3.427f)
                lineTo(24f, 11.983f)
                lineToRelative(-3.426f, -3.426f)
                lineToRelative(-8.591f, 8.59f)
                close()
            }
        }.build()
        return _Paloaltonetworks!!
    }

@Suppress("ObjectPropertyName")
private var _Paloaltonetworks: ImageVector? = null
