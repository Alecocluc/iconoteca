package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotateUp: ImageVector
    get() {
        if (_TextRotateUp != null) {
            return _TextRotateUp!!
        }
        _TextRotateUp = ImageVector.Builder(
            name = "TextRotateUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(704f, 234f)
                lineTo(673f, 265f)
                quadTo(664f, 274f, 652f, 274f)
                quadTo(640f, 274f, 631f, 265f)
                quadTo(622f, 256f, 622f, 244f)
                quadTo(622f, 232f, 631f, 223f)
                lineTo(713f, 141f)
                quadTo(722f, 132f, 734f, 132f)
                quadTo(746f, 132f, 755f, 141f)
                lineTo(838f, 222f)
                quadTo(847f, 231f, 846.5f, 243.5f)
                quadTo(846f, 256f, 837f, 265f)
                quadTo(828f, 273f, 816f, 273.5f)
                quadTo(804f, 274f, 795f, 265f)
                lineTo(764f, 234f)
                lineTo(764f, 770f)
                quadTo(764f, 783f, 755.5f, 791.5f)
                quadTo(747f, 800f, 734f, 800f)
                quadTo(721f, 800f, 712.5f, 791.5f)
                quadTo(704f, 783f, 704f, 770f)
                lineTo(704f, 234f)
                close()
                moveTo(452f, 583f)
                lineTo(543f, 616f)
                quadTo(551f, 619f, 555.5f, 625.5f)
                quadTo(560f, 632f, 560f, 640f)
                quadTo(560f, 654f, 549f, 661.5f)
                quadTo(538f, 669f, 525f, 664f)
                lineTo(140f, 520f)
                quadTo(131f, 517f, 125.5f, 509.5f)
                quadTo(120f, 502f, 120f, 492f)
                lineTo(120f, 468f)
                quadTo(120f, 458f, 125.5f, 450.5f)
                quadTo(131f, 443f, 140f, 439f)
                lineTo(526f, 296f)
                quadTo(539f, 291f, 549.5f, 298.5f)
                quadTo(560f, 306f, 560f, 320f)
                quadTo(560f, 328f, 555.5f, 334.5f)
                quadTo(551f, 341f, 543f, 344f)
                lineTo(452f, 377f)
                lineTo(452f, 583f)
                close()
                moveTo(405f, 566f)
                lineTo(405f, 394f)
                lineTo(172f, 478f)
                lineTo(172f, 482f)
                lineTo(405f, 566f)
                close()
            }
        }.build()
        return _TextRotateUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateUp: ImageVector? = null
