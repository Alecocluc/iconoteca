package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pkgsrc: ImageVector
    get() {
        if (_Pkgsrc != null) {
            return _Pkgsrc!!
        }
        _Pkgsrc = ImageVector.Builder(
            name = "Pkgsrc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.908f, 8.763f)
                lineToRelative(9.157f, -5.132f)
                lineTo(11.25f, 0f)
                lineTo(1.62f, 4.42f)
                close()
                moveToRelative(1.5f, 2.29f)
                lineToRelative(9f, -5.368f)
                lineToRelative(-0.948f, 11.84f)
                lineToRelative(-8.191f, 6.382f)
                close()
                moveTo(0.593f, 6.712f)
                lineTo(1.619f, 18.79f)
                lineTo(11.922f, 24f)
                lineToRelative(-0.12f, -12.788f)
                close()
            }
        }.build()
        return _Pkgsrc!!
    }

@Suppress("ObjectPropertyName")
private var _Pkgsrc: ImageVector? = null
