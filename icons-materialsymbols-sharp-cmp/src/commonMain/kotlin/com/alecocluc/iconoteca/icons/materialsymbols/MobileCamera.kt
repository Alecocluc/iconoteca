package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileCamera: ImageVector
    get() {
        if (_MobileCamera != null) {
            return _MobileCamera!!
        }
        _MobileCamera = ImageVector.Builder(
            name = "MobileCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 700f)
                lineTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 700f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(698f, 700f)
                lineTo(758f, 700f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 260f)
                lineTo(698f, 260f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 700f)
                close()
                moveTo(520f, 640f)
                lineTo(520f, 360f)
                lineTo(620f, 360f)
                lineTo(660f, 320f)
                lineTo(740f, 320f)
                lineTo(780f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 640f)
                lineTo(520f, 640f)
                close()
                moveTo(749.5f, 549.5f)
                quadTo(770f, 529f, 770f, 500f)
                quadTo(770f, 471f, 749.5f, 450.5f)
                quadTo(729f, 430f, 700f, 430f)
                quadTo(671f, 430f, 650.5f, 450.5f)
                quadTo(630f, 471f, 630f, 500f)
                quadTo(630f, 529f, 650.5f, 549.5f)
                quadTo(671f, 570f, 700f, 570f)
                quadTo(729f, 570f, 749.5f, 549.5f)
                close()
            }
        }.build()
        return _MobileCamera!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCamera: ImageVector? = null
