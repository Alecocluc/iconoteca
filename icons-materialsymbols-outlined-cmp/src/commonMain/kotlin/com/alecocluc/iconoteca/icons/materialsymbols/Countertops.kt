package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Countertops: ImageVector
    get() {
        if (_Countertops != null) {
            return _Countertops!!
        }
        _Countertops = ImageVector.Builder(
            name = "Countertops",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 460f)
                lineTo(80f, 460f)
                lineTo(80f, 400f)
                lineTo(230f, 400f)
                quadTo(201.13f, 400f, 180.56f, 379.44f)
                quadTo(160f, 358.87f, 160f, 330f)
                lineTo(160f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 330f)
                quadTo(390f, 358.87f, 369.44f, 379.44f)
                quadTo(348.88f, 400f, 320f, 400f)
                lineTo(680f, 400f)
                lineTo(680f, 270f)
                quadTo(680f, 248.75f, 665.68f, 234.37f)
                quadTo(651.35f, 220f, 630.18f, 220f)
                quadTo(609f, 220f, 594.5f, 235f)
                quadTo(580f, 250f, 581f, 270f)
                lineTo(520f, 270f)
                quadTo(521f, 224f, 552.91f, 192f)
                quadTo(584.82f, 160f, 630.41f, 160f)
                quadTo(676f, 160f, 708f, 192.08f)
                quadTo(740f, 224.17f, 740f, 270f)
                lineTo(740f, 400f)
                lineTo(880f, 400f)
                lineTo(880f, 460f)
                lineTo(800f, 460f)
                lineTo(800f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(220f, 340f)
                lineTo(330f, 340f)
                lineTo(330f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 340f)
                close()
                moveTo(220f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 460f)
                lineTo(220f, 460f)
                lineTo(220f, 740f)
                close()
                moveTo(510f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 460f)
                lineTo(510f, 460f)
                lineTo(510f, 740f)
                close()
                moveTo(220f, 340f)
                lineTo(330f, 340f)
                lineTo(220f, 340f)
                close()
                moveTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(220f, 740f)
                close()
            }
        }.build()
        return _Countertops!!
    }

@Suppress("ObjectPropertyName")
private var _Countertops: ImageVector? = null
