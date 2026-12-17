package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Digg: ImageVector
    get() {
        if (_Digg != null) {
            return _Digg!!
        }
        _Digg = ImageVector.Builder(
            name = "Digg",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81.7f, 172.3f)
                lineToRelative(-81.7f, 0f)
                lineToRelative(0f, 174.4f)
                lineToRelative(132.7f, 0f)
                lineToRelative(0f, -250.7f)
                lineToRelative(-51f, 0f)
                lineToRelative(0f, 76.3f)
                close()
                moveToRelative(0f, 133.4f)
                lineToRelative(-30.8f, 0f)
                lineToRelative(0f, -92.3f)
                lineToRelative(30.8f, 0f)
                lineToRelative(0f, 92.3f)
                close()
                moveTo(378.9f, 172.3f)
                lineToRelative(0f, 174.4f)
                lineToRelative(81.8f, 0f)
                lineToRelative(0f, 28.5f)
                lineToRelative(-81.8f, 0f)
                lineToRelative(0f, 40.8f)
                lineToRelative(133.1f, 0f)
                lineToRelative(0f, -243.7f)
                lineToRelative(-133.1f, 0f)
                close()
                moveToRelative(81.8f, 133.4f)
                lineToRelative(-30.8f, 0f)
                lineToRelative(0f, -92.3f)
                lineToRelative(30.8f, 0f)
                lineToRelative(0f, 92.3f)
                close()
                moveToRelative(-235.6f, 41f)
                lineToRelative(82.1f, 0f)
                lineToRelative(0f, 28.5f)
                lineToRelative(-82.1f, 0f)
                lineToRelative(0f, 40.8f)
                lineToRelative(133.3f, 0f)
                lineToRelative(0f, -243.7f)
                lineToRelative(-133.3f, 0f)
                lineToRelative(0f, 174.4f)
                close()
                moveToRelative(51.2f, -133.3f)
                lineToRelative(30.8f, 0f)
                lineToRelative(0f, 92.3f)
                lineToRelative(-30.8f, 0f)
                lineToRelative(0f, -92.3f)
                close()
                moveTo(153.3f, 96f)
                lineToRelative(51.3f, 0f)
                lineToRelative(0f, 51f)
                lineToRelative(-51.3f, 0f)
                lineToRelative(0f, -51f)
                close()
                moveToRelative(0f, 76.3f)
                lineToRelative(51.3f, 0f)
                lineToRelative(0f, 174.4f)
                lineToRelative(-51.3f, 0f)
                lineToRelative(0f, -174.4f)
                close()
            }
        }.build()
        return _Digg!!
    }

@Suppress("ObjectPropertyName")
private var _Digg: ImageVector? = null
