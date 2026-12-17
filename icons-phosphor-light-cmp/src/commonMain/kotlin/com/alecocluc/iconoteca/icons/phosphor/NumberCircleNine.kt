package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleNine: ImageVector
    get() {
        if (_NumberCircleNine != null) {
            return _NumberCircleNine!!
        }
        _NumberCircleNine = ImageVector.Builder(
            name = "NumberCircleNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(145f, 78.55f)
                arcTo(34f, 34f, 0f, true, false, 127.94f, 142f)
                arcToRelative(33.56f, 33.56f, 0f, false, false, 5.67f, -0.49f)
                lineToRelative(-18.76f, 31.42f)
                arcToRelative(6f, 6f, 0f, false, false, 10.3f, 6.16f)
                lineTo(157.45f, 125f)
                arcTo(34f, 34f, 0f, false, false, 145f, 78.55f)
                close()
                moveTo(147.06f, 119f)
                verticalLineToRelative(0f)
                arcTo(22f, 22f, 0f, true, true, 139f, 89f)
                arcTo(22f, 22f, 0f, false, true, 147.05f, 119f)
                close()
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
            }
        }.build()
        return _NumberCircleNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleNine: ImageVector? = null
