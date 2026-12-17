package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Logstash: ImageVector
    get() {
        if (_Logstash != null) {
            return _Logstash!!
        }
        _Logstash = ImageVector.Builder(
            name = "Logstash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.745f, 24f)
                horizontalLineToRelative(8.291f)
                verticalLineToRelative(-9.164f)
                horizontalLineToRelative(-8.29f)
                close()
                moveToRelative(-2.618f, 0f)
                horizontalLineToRelative(0.437f)
                verticalLineToRelative(-9.164f)
                horizontalLineToRelative(-9.6f)
                arcTo(9.163f, 9.163f, 0f, false, false, 11.127f, 24f)
                moveToRelative(0.438f, -9.164f)
                horizontalLineToRelative(-9.6f)
                verticalLineTo(0f)
                horizontalLineToRelative(0.873f)
                arcToRelative(8.727f, 8.727f, 0f, false, true, 8.727f, 8.727f)
                close()
            }
        }.build()
        return _Logstash!!
    }

@Suppress("ObjectPropertyName")
private var _Logstash: ImageVector? = null
