package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Peace: ImageVector
    get() {
        if (_Peace != null) {
            return _Peace!!
        }
        _Peace = ImageVector.Builder(
            name = "Peace",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 445.3f)
                lineToRelative(0f, -121.8f)
                lineToRelative(-94.3f, 77.1f)
                curveToRelative(26.1f, 22.8f, 58.5f, 38.7f, 94.3f, 44.7f)
                close()
                moveTo(89.2f, 351.1f)
                lineTo(224f, 240.8f)
                lineTo(224f, 66.7f)
                curveToRelative(-90.8f, 15.2f, -160f, 94.2f, -160f, 189.3f)
                curveToRelative(0f, 34.6f, 9.2f, 67.1f, 25.2f, 95.1f)
                close()
                moveToRelative(293.1f, 49.5f)
                lineToRelative(-94.3f, -77.1f)
                lineToRelative(0f, 121.8f)
                curveToRelative(35.7f, -6f, 68.1f, -21.9f, 94.3f, -44.7f)
                close()
                moveToRelative(40.6f, -49.5f)
                curveToRelative(16f, -28f, 25.2f, -60.5f, 25.2f, -95.1f)
                curveToRelative(0f, -95.1f, -69.2f, -174.1f, -160f, -189.3f)
                lineToRelative(0f, 174.2f)
                lineToRelative(134.8f, 110.3f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null
