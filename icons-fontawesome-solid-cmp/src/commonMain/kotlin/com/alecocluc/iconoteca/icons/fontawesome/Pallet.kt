package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Pallet: ImageVector
    get() {
        if (_Pallet != null) {
            return _Pallet!!
        }
        _Pallet = ImageVector.Builder(
            name = "Pallet",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 320f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 320f)
                close()
                moveToRelative(96f, 64f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _Pallet!!
    }

@Suppress("ObjectPropertyName")
private var _Pallet: ImageVector? = null
