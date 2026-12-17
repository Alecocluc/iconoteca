package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserTie: ImageVector
    get() {
        if (_UserTie != null) {
            return _UserTie!!
        }
        _UserTie = ImageVector.Builder(
            name = "UserTie",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 248f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                close()
                moveToRelative(-30.5f, 56f)
                lineToRelative(61f, 0f)
                curveToRelative(9.7f, 0f, 17.5f, 7.8f, 17.5f, 17.5f)
                curveToRelative(0f, 4.2f, -1.5f, 8.2f, -4.2f, 11.4f)
                lineToRelative(-27.4f, 32f)
                lineToRelative(31f, 115.1f)
                lineToRelative(0.6f, 0f)
                lineToRelative(34.6f, -138.5f)
                curveToRelative(2.2f, -8.7f, 11.1f, -14f, 19.5f, -10.8f)
                curveToRelative(61.9f, 23.6f, 105.9f, 83.6f, 105.9f, 153.8f)
                curveToRelative(0f, 15.1f, -12.3f, 27.4f, -27.4f, 27.4f)
                lineTo(43.4f, 512f)
                curveToRelative(-15.1f, 0f, -27.4f, -12.3f, -27.4f, -27.4f)
                curveToRelative(0f, -70.2f, 44f, -130.2f, 105.9f, -153.8f)
                curveToRelative(8.4f, -3.2f, 17.3f, 2.1f, 19.5f, 10.8f)
                lineToRelative(34.6f, 138.5f)
                lineToRelative(0.6f, 0f)
                lineToRelative(31f, -115.1f)
                lineToRelative(-27.4f, -32f)
                curveToRelative(-2.7f, -3.2f, -4.2f, -7.2f, -4.2f, -11.4f)
                curveToRelative(0f, -9.7f, 7.8f, -17.5f, 17.5f, -17.5f)
                close()
            }
        }.build()
        return _UserTie!!
    }

@Suppress("ObjectPropertyName")
private var _UserTie: ImageVector? = null
