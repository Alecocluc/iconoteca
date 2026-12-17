package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Acute: ImageVector
    get() {
        if (_Acute != null) {
            return _Acute!!
        }
        _Acute = ImageVector.Builder(
            name = "Acute",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 800f)
                quadTo(466f, 800f, 373f, 707f)
                quadTo(280f, 614f, 280f, 480f)
                quadTo(280f, 346f, 373f, 253f)
                quadTo(466f, 160f, 600f, 160f)
                quadTo(734f, 160f, 827f, 253f)
                quadTo(920f, 346f, 920f, 480f)
                quadTo(920f, 614f, 827f, 707f)
                quadTo(734f, 800f, 600f, 800f)
                close()
                moveTo(599.76f, 740f)
                quadTo(708f, 740f, 784f, 664.24f)
                quadTo(860f, 588.47f, 860f, 480.24f)
                quadTo(860f, 372f, 784.24f, 296f)
                quadTo(708.47f, 220f, 600.24f, 220f)
                quadTo(492f, 220f, 416f, 295.76f)
                quadTo(340f, 371.53f, 340f, 479.76f)
                quadTo(340f, 588f, 415.76f, 664f)
                quadTo(491.53f, 740f, 599.76f, 740f)
                close()
                moveTo(702f, 623f)
                lineTo(744f, 581f)
                lineTo(630f, 467f)
                lineTo(630f, 320f)
                lineTo(570f, 320f)
                lineTo(570f, 492f)
                lineTo(702f, 623f)
                close()
                moveTo(80f, 350f)
                lineTo(80f, 290f)
                lineTo(240f, 290f)
                lineTo(240f, 350f)
                lineTo(80f, 350f)
                close()
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(240f, 450f)
                lineTo(240f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(80f, 670f)
                lineTo(80f, 610f)
                lineTo(240f, 610f)
                lineTo(240f, 670f)
                lineTo(80f, 670f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _Acute!!
    }

@Suppress("ObjectPropertyName")
private var _Acute: ImageVector? = null
