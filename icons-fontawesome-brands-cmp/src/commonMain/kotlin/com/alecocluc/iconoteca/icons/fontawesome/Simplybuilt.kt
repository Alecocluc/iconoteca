package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Simplybuilt: ImageVector
    get() {
        if (_Simplybuilt != null) {
            return _Simplybuilt!!
        }
        _Simplybuilt = ImageVector.Builder(
            name = "Simplybuilt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481.6f, 64f)
                lineToRelative(-106f, 0f)
                curveTo(361.1f, 64f, 349f, 75.8f, 349f, 90.3f)
                lineToRelative(0f, 39.6f)
                lineToRelative(-185.3f, 0f)
                lineToRelative(0f, -39.6f)
                curveToRelative(0f, -14.5f, -12f, -26.3f, -26.6f, -26.3f)
                lineToRelative(-106f, 0f)
                curveTo(16.5f, 64f, 4.7f, 75.8f, 4.7f, 90.3f)
                lineToRelative(0f, 331.4f)
                curveToRelative(0f, 14.5f, 11.8f, 26.3f, 26.6f, 26.3f)
                lineToRelative(450.4f, 0f)
                curveToRelative(14.8f, 0f, 26.6f, -11.8f, 26.6f, -26.3f)
                lineToRelative(0f, -331.4f)
                curveToRelative(-0.2f, -14.5f, -12f, -26.3f, -26.7f, -26.3f)
                close()
                moveTo(150.5f, 222.7f)
                arcToRelative(66.5f, 66.5f, 0f, true, true, -0.3f, 133.1f)
                arcToRelative(66.5f, 66.5f, 0f, true, true, 0.3f, -133.1f)
                close()
                moveToRelative(211.9f, 0.1f)
                arcToRelative(66.5f, 66.5f, 0f, true, true, 0.3f, 132.9f)
                arcToRelative(66.5f, 66.5f, 0f, true, true, -0.3f, -132.9f)
                close()
            }
        }.build()
        return _Simplybuilt!!
    }

@Suppress("ObjectPropertyName")
private var _Simplybuilt: ImageVector? = null
