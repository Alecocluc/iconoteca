package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckFront: ImageVector
    get() {
        if (_TruckFront != null) {
            return _TruckFront!!
        }
        _TruckFront = ImageVector.Builder(
            name = "TruckFront",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 112f)
                curveTo(0f, 67.8f, 35.8f, 32f, 80f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 26.2f, -12.6f, 49.4f, -32f, 64f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -48f)
                curveTo(12.6f, 417.4f, 0f, 394.2f, 0f, 368f)
                lineTo(0f, 112f)
                close()
                moveToRelative(96f, 80f)
                lineToRelative(0f, 64f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveToRelative(32f, 160f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(224f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _TruckFront!!
    }

@Suppress("ObjectPropertyName")
private var _TruckFront: ImageVector? = null
