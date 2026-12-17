package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Merck: ImageVector
    get() {
        if (_Merck != null) {
            return _Merck!!
        }
        _Merck = ImageVector.Builder(
            name = "Merck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                close()
                moveToRelative(6f, -6f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                curveToRelative(0f, 3.314f, -2.686f, 6f, -6f, 6f)
            }
        }.build()
        return _Merck!!
    }

@Suppress("ObjectPropertyName")
private var _Merck: ImageVector? = null
