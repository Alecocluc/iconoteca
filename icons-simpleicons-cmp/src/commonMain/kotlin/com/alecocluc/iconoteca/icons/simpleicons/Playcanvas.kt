package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Playcanvas: ImageVector
    get() {
        if (_Playcanvas != null) {
            return _Playcanvas!!
        }
        _Playcanvas = ImageVector.Builder(
            name = "Playcanvas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.115f, 0f)
                lineToRelative(-0.002f, 3.414f)
                lineToRelative(5.823f, 3.41f)
                lineToRelative(-5.82f, 3.414f)
                lineToRelative(-0.003f, 3.412f)
                lineToRelative(11.774f, -6.826f)
                close()
                moveToRelative(11.77f, 10.35f)
                lineTo(6.113f, 17.174f)
                lineTo(17.887f, 24f)
                lineToRelative(-0.002f, -3.414f)
                lineToRelative(-5.82f, -3.412f)
                lineToRelative(5.822f, -3.412f)
                close()
            }
        }.build()
        return _Playcanvas!!
    }

@Suppress("ObjectPropertyName")
private var _Playcanvas: ImageVector? = null
