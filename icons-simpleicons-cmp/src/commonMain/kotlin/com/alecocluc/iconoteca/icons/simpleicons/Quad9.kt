package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quad9: ImageVector
    get() {
        if (_Quad9 != null) {
            return _Quad9!!
        }
        _Quad9 = ImageVector.Builder(
            name = "Quad9",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.822f, 24f)
                horizontalLineToRelative(5.608f)
                lineToRelative(6.331f, -9.48f)
                curveToRelative(1.463f, -2.185f, 2.288f, -4.197f, 2.288f, -6.4f)
                curveTo(21.05f, 3.458f, 17.144f, 0f, 12f, 0f)
                curveTo(6.822f, 0f, 2.95f, 3.493f, 2.95f, 8.207f)
                curveToRelative(0f, 4.507f, 3.459f, 8f, 8.345f, 8f)
                curveToRelative(0.413f, 0f, 0.757f, -0.018f, 1.083f, -0.07f)
                close()
                moveTo(12f, 12.129f)
                curveToRelative(-2.426f, 0f, -4.215f, -1.634f, -4.215f, -3.957f)
                curveToRelative(0f, -2.34f, 1.79f, -3.957f, 4.215f, -3.957f)
                curveToRelative(2.409f, 0f, 4.215f, 1.617f, 4.215f, 3.957f)
                curveToRelative(0f, 2.323f, -1.806f, 3.957f, -4.215f, 3.957f)
                close()
            }
        }.build()
        return _Quad9!!
    }

@Suppress("ObjectPropertyName")
private var _Quad9: ImageVector? = null
