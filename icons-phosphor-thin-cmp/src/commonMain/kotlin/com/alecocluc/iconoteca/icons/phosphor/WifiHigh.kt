package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WifiHigh: ImageVector
    get() {
        if (_WifiHigh != null) {
            return _WifiHigh!!
        }
        _WifiHigh = ImageVector.Builder(
            name = "WifiHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 204f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 204f)
                close()
                moveTo(234.54f, 90.1f)
                arcToRelative(168f, 168f, 0f, false, false, -213.08f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 5.08f, 6.18f)
                arcToRelative(160f, 160f, 0f, false, true, 202.92f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 5.08f, -6.18f)
                close()
                moveToRelative(-32.06f, 35.81f)
                arcToRelative(120f, 120f, 0f, false, false, -149f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, 6.27f)
                arcToRelative(112f, 112f, 0f, false, true, 139f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, -6.27f)
                close()
                moveToRelative(-32.13f, 35.86f)
                arcToRelative(72f, 72f, 0f, false, false, -84.7f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4.7f, 6.46f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, 75.3f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 5.58f, -0.87f)
                arcTo(4f, 4f, 0f, false, false, 170.35f, 161.77f)
                close()
            }
        }.build()
        return _WifiHigh!!
    }

@Suppress("ObjectPropertyName")
private var _WifiHigh: ImageVector? = null
