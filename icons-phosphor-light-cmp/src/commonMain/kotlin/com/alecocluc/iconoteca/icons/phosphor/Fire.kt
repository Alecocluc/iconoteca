package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Fire: ImageVector
    get() {
        if (_Fire != null) {
            return _Fire!!
        }
        _Fire = ImageVector.Builder(
            name = "Fire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(181.92f, 153f)
                arcTo(55.58f, 55.58f, 0f, false, true, 137f, 197.92f)
                arcToRelative(7f, 7f, 0f, false, true, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -1f, -11.92f)
                curveToRelative(17.38f, -2.92f, 32.13f, -17.68f, 35.08f, -35.08f)
                arcToRelative(6f, 6f, 0f, true, true, 11.84f, 2f)
                close()
                moveTo(214f, 144f)
                arcToRelative(86f, 86f, 0f, false, true, -172f, 0f)
                curveToRelative(0f, -27.47f, 10.85f, -55.61f, 32.25f, -83.64f)
                arcToRelative(6f, 6f, 0f, false, true, 9f, -0.67f)
                lineToRelative(26.34f, 25.56f)
                lineToRelative(23.09f, -63.31f)
                arcToRelative(6f, 6f, 0f, false, true, 9.47f, -2.56f)
                curveTo(163.72f, 37.33f, 214f, 85.4f, 214f, 144f)
                close()
                moveToRelative(-12f, 0f)
                curveToRelative(0f, -48.4f, -38.65f, -89.84f, -61.07f, -109.8f)
                lineTo(117.64f, 98.06f)
                arcToRelative(6f, 6f, 0f, false, true, -9.82f, 2.25f)
                lineToRelative(-28f, -27.22f)
                curveTo(62.67f, 97.13f, 54f, 121f, 54f, 144f)
                arcToRelative(74f, 74f, 0f, false, false, 148f, 0f)
                close()
            }
        }.build()
        return _Fire!!
    }

@Suppress("ObjectPropertyName")
private var _Fire: ImageVector? = null
