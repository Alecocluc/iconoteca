package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kibana: ImageVector
    get() {
        if (_Kibana != null) {
            return _Kibana!!
        }
        _Kibana = ImageVector.Builder(
            name = "Kibana",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.625f, 0f)
                verticalLineToRelative(21.591f)
                lineTo(21.375f, 0f)
                close()
                moveToRelative(10.864f, 12.47f)
                lineTo(3.477f, 24f)
                horizontalLineToRelative(17.522f)
                arcToRelative(18.755f, 18.755f, 0f, false, false, -7.51f, -11.53f)
                close()
            }
        }.build()
        return _Kibana!!
    }

@Suppress("ObjectPropertyName")
private var _Kibana: ImageVector? = null
