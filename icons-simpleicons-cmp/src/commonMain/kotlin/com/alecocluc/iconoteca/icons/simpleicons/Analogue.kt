package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Analogue: ImageVector
    get() {
        if (_Analogue != null) {
            return _Analogue!!
        }
        _Analogue = ImageVector.Builder(
            name = "Analogue",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.468f, 12.804f)
                arcToRelative(5.145f, 5.145f, 0f, true, false, -0.644f, 10.27f)
                arcToRelative(5.145f, 5.145f, 0f, false, false, 0.644f, -10.27f)
                close()
                moveToRelative(17.841f, 2.562f)
                lineTo(16.45f, 3.484f)
                arcToRelative(5.146f, 5.146f, 0f, false, false, -8.912f, 5.15f)
                lineToRelative(6.86f, 11.878f)
                arcToRelative(5.148f, 5.148f, 0f, false, false, 7.031f, 1.885f)
                arcToRelative(5.146f, 5.146f, 0f, false, false, 1.881f, -7.031f)
                close()
            }
        }.build()
        return _Analogue!!
    }

@Suppress("ObjectPropertyName")
private var _Analogue: ImageVector? = null
