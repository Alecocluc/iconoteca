package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Palantir: ImageVector
    get() {
        if (_Palantir != null) {
            return _Palantir!!
        }
        _Palantir = ImageVector.Builder(
            name = "Palantir",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.147f, 18f)
                lineTo(12f, 21.178f)
                lineTo(3.853f, 18f)
                lineTo(2.5f, 20.343f)
                lineTo(12f, 24f)
                lineToRelative(9.5f, -3.657f)
                lineTo(20.147f, 18f)
                close()
                moveTo(12f, 0f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0f, -19f)
                close()
                moveToRelative(0f, 16.078f)
                arcToRelative(6.568f, 6.568f, 0f, true, true, 0f, -13.136f)
                arcToRelative(6.568f, 6.568f, 0f, false, true, 0f, 13.136f)
                close()
            }
        }.build()
        return _Palantir!!
    }

@Suppress("ObjectPropertyName")
private var _Palantir: ImageVector? = null
