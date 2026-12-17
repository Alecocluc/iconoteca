package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PermCameraMic: ImageVector
    get() {
        if (_PermCameraMic != null) {
            return _PermCameraMic!!
        }
        _PermCameraMic = ImageVector.Builder(
            name = "PermCameraMic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(880f, 207f)
                lineTo(880f, 840f)
                lineTo(509f, 840f)
                lineTo(509f, 699f)
                quadTo(596f, 688f, 654.5f, 624.5f)
                quadTo(713f, 561f, 713f, 474f)
                lineTo(653f, 474f)
                quadTo(653f, 544f, 602.05f, 592f)
                quadTo(551.1f, 640f, 479.55f, 640f)
                quadTo(408f, 640f, 357f, 592f)
                quadTo(306f, 544f, 306f, 474f)
                lineTo(246f, 474f)
                quadTo(246f, 561f, 304f, 624.5f)
                quadTo(362f, 688f, 449f, 699f)
                lineTo(449f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(479.55f, 540f)
                quadTo(507f, 540f, 526.5f, 520.61f)
                quadTo(546f, 501.23f, 546f, 474f)
                lineTo(546f, 300f)
                quadTo(546f, 272.78f, 526.61f, 253.39f)
                quadTo(507.23f, 234f, 480f, 234f)
                quadTo(452.36f, 234f, 432.68f, 253f)
                quadTo(413f, 272f, 413f, 300f)
                lineTo(413f, 474f)
                quadTo(413f, 502f, 432.55f, 521f)
                quadTo(452.1f, 540f, 479.55f, 540f)
                close()
            }
        }.build()
        return _PermCameraMic!!
    }

@Suppress("ObjectPropertyName")
private var _PermCameraMic: ImageVector? = null
