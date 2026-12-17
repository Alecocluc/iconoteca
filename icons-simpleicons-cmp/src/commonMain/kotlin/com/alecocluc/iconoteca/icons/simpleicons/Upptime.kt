package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Upptime: ImageVector
    get() {
        if (_Upptime != null) {
            return _Upptime!!
        }
        _Upptime = ImageVector.Builder(
            name = "Upptime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.86f, 15.68f)
                curveToRelative(1.926f, 0f, 3.489f, 1.526f, 3.489f, 3.406f)
                curveToRelative(0f, 1.88f, -1.563f, 3.407f, -3.488f, 3.407f)
                curveToRelative(-1.926f, 0f, -3.489f, -1.526f, -3.489f, -3.407f)
                curveToRelative(0f, -1.88f, 1.563f, -3.407f, 3.489f, -3.407f)
                close()
                moveTo(24f, 14.884f)
                lineTo(12f, 1.507f)
                lineTo(0f, 14.885f)
                lineToRelative(3.158f, 3.52f)
                lineTo(12f, 8.548f)
                lineToRelative(8.842f, 9.857f)
                lineTo(24f, 14.885f)
                close()
            }
        }.build()
        return _Upptime!!
    }

@Suppress("ObjectPropertyName")
private var _Upptime: ImageVector? = null
