package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlashAuto: ImageVector
    get() {
        if (_FlashAuto != null) {
            return _FlashAuto!!
        }
        _FlashAuto = ImageVector.Builder(
            name = "FlashAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 688f)
                lineTo(446f, 420f)
                lineTo(320f, 420f)
                lineTo(401f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 500f)
                lineTo(260f, 500f)
                lineTo(260f, 688f)
                close()
                moveTo(200f, 880f)
                lineTo(200f, 560f)
                lineTo(80f, 560f)
                lineTo(80f, 80f)
                lineTo(480f, 80f)
                lineTo(400f, 360f)
                lineTo(560f, 360f)
                lineTo(200f, 880f)
                close()
                moveTo(260f, 500f)
                lineTo(140f, 500f)
                lineTo(260f, 500f)
                close()
                moveTo(567f, 446f)
                lineTo(717f, 61f)
                lineTo(770f, 61f)
                lineTo(920f, 446f)
                lineTo(864f, 446f)
                lineTo(821f, 334f)
                lineTo(666f, 334f)
                lineTo(623f, 446f)
                lineTo(567f, 446f)
                close()
                moveTo(682f, 287f)
                lineTo(805f, 287f)
                lineTo(751f, 139f)
                lineTo(736f, 139f)
                lineTo(682f, 287f)
                close()
            }
        }.build()
        return _FlashAuto!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAuto: ImageVector? = null
