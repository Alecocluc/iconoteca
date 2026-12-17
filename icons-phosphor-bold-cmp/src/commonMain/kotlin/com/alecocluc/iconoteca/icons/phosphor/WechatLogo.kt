package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WechatLogo: ImageVector
    get() {
        if (_WechatLogo != null) {
            return _WechatLogo!!
        }
        _WechatLogo = ImageVector.Builder(
            name = "WechatLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.06f, 187.69f)
                arcTo(84f, 84f, 0f, false, false, 172.33f, 68.91f)
                arcTo(84f, 84f, 0f, true, false, 19.94f, 139.69f)
                lineTo(12.7f, 165.05f)
                arcTo(18f, 18f, 0f, false, false, 30f, 188f)
                arcTo(17.8f, 17.8f, 0f, false, false, 35f, 187.3f)
                lineToRelative(25.35f, -7.24f)
                arcToRelative(82.4f, 82.4f, 0f, false, false, 23.42f, 7f)
                arcToRelative(84f, 84f, 0f, false, false, 112f, 41f)
                lineToRelative(25.36f, 7.24f)
                arcToRelative(18f, 18f, 0f, false, false, 22.25f, -22.25f)
                close()
                moveToRelative(-168.78f, -31f)
                arcToRelative(12f, 12f, 0f, false, false, -9.05f, -1f)
                lineToRelative(-19.49f, 5.57f)
                lineToRelative(5.57f, -19.49f)
                arcToRelative(12f, 12f, 0f, false, false, -1f, -9.05f)
                arcTo(60f, 60f, 0f, false, true, 145f, 69.37f)
                arcToRelative(84f, 84f, 0f, false, false, -68.55f, 91.39f)
                arcTo(60.34f, 60.34f, 0f, false, true, 67.28f, 156.7f)
                close()
                moveToRelative(144.41f, 33.07f)
                lineToRelative(5.57f, 19.49f)
                lineToRelative(-19.49f, -5.57f)
                arcToRelative(12f, 12f, 0f, false, false, -9.05f, 1f)
                arcToRelative(60f, 60f, 0f, true, true, 24f, -24f)
                arcTo(12f, 12f, 0f, false, false, 211.69f, 189.77f)
                close()
                moveTo(152f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 152f, 144f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 144f)
                close()
            }
        }.build()
        return _WechatLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WechatLogo: ImageVector? = null
