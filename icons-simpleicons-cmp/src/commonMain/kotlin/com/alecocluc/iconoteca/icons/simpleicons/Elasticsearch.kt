package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elasticsearch: ImageVector
    get() {
        if (_Elasticsearch != null) {
            return _Elasticsearch!!
        }
        _Elasticsearch = ImageVector.Builder(
            name = "Elasticsearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.394f, 0f)
                curveTo(8.683f, 0f, 4.609f, 2.716f, 2.644f, 6.667f)
                horizontalLineToRelative(15.641f)
                arcToRelative(4.77f, 4.77f, 0f, false, false, 3.073f, -1.11f)
                curveToRelative(0.446f, -0.375f, 0.864f, -0.785f, 1.247f, -1.243f)
                lineToRelative(0.001f, -0.002f)
                arcTo(11.974f, 11.974f, 0f, false, false, 13.394f, 0f)
                close()
                moveTo(1.804f, 8.889f)
                arcToRelative(12.009f, 12.009f, 0f, false, false, 0f, 6.222f)
                horizontalLineToRelative(14.7f)
                arcToRelative(3.111f, 3.111f, 0f, true, false, 0f, -6.222f)
                close()
                moveToRelative(0.84f, 8.444f)
                curveTo(4.61f, 21.283f, 8.684f, 24f, 13.395f, 24f)
                curveToRelative(3.701f, 0f, 7.011f, -1.677f, 9.212f, -4.312f)
                lineToRelative(-0.001f, -0.002f)
                arcToRelative(9.958f, 9.958f, 0f, false, false, -1.247f, -1.243f)
                arcToRelative(4.77f, 4.77f, 0f, false, false, -3.073f, -1.11f)
                close()
            }
        }.build()
        return _Elasticsearch!!
    }

@Suppress("ObjectPropertyName")
private var _Elasticsearch: ImageVector? = null
