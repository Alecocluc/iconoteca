package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlescholar: ImageVector
    get() {
        if (_Googlescholar != null) {
            return _Googlescholar!!
        }
        _Googlescholar = ImageVector.Builder(
            name = "Googlescholar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.242f, 13.769f)
                lineTo(0f, 9.5f)
                lineTo(12f, 0f)
                lineToRelative(12f, 9.5f)
                lineToRelative(-5.242f, 4.269f)
                curveTo(17.548f, 11.249f, 14.978f, 9.5f, 12f, 9.5f)
                curveToRelative(-2.977f, 0f, -5.548f, 1.748f, -6.758f, 4.269f)
                close()
                moveTo(12f, 10f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
            }
        }.build()
        return _Googlescholar!!
    }

@Suppress("ObjectPropertyName")
private var _Googlescholar: ImageVector? = null
