package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Print: ImageVector
    get() {
        if (_Print != null) {
            return _Print!!
        }
        _Print = ImageVector.Builder(
            name = "Print",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(64f, 28.7f, 92.7f, 0f, 128f, 0f)
                lineTo(341.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineToRelative(42.5f, 42.5f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineToRelative(0f, 37.5f)
                lineToRelative(-384f, 0f)
                lineToRelative(0f, -80f)
                close()
                moveTo(0f, 256f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                close()
                moveTo(128f, 416f)
                lineToRelative(0f, 32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(456f, 272f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _Print!!
    }

@Suppress("ObjectPropertyName")
private var _Print: ImageVector? = null
