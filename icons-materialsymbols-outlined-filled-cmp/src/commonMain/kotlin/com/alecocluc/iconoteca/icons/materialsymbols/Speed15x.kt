package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed15x: ImageVector
    get() {
        if (_Speed15x != null) {
            return _Speed15x!!
        }
        _Speed15x = ImageVector.Builder(
            name = "Speed15x",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 683f)
                lineTo(245f, 623f)
                lineTo(305f, 623f)
                lineTo(305f, 683f)
                lineTo(245f, 683f)
                close()
                moveTo(123f, 683f)
                lineTo(123f, 337f)
                lineTo(40f, 337f)
                lineTo(40f, 277f)
                lineTo(183f, 277f)
                lineTo(183f, 683f)
                lineTo(123f, 683f)
                close()
                moveTo(639f, 680f)
                lineTo(753f, 474f)
                lineTo(644f, 280f)
                lineTo(709f, 280f)
                lineTo(789f, 423f)
                lineTo(868f, 280f)
                lineTo(933f, 280f)
                lineTo(825f, 474f)
                lineTo(940f, 680f)
                lineTo(876f, 680f)
                lineTo(789f, 526f)
                lineTo(704f, 680f)
                lineTo(639f, 680f)
                close()
                moveTo(367f, 683f)
                lineTo(367f, 623f)
                lineTo(517f, 623f)
                lineTo(517f, 508f)
                lineTo(367f, 508f)
                lineTo(367f, 277f)
                lineTo(577f, 277f)
                lineTo(577f, 337f)
                lineTo(427f, 337f)
                lineTo(427f, 448f)
                lineTo(517f, 448f)
                quadTo(541f, 448f, 559f, 466f)
                quadTo(577f, 484f, 577f, 508f)
                lineTo(577f, 623f)
                quadTo(577f, 647f, 559f, 665f)
                quadTo(541f, 683f, 517f, 683f)
                lineTo(367f, 683f)
                close()
            }
        }.build()
        return _Speed15x!!
    }

@Suppress("ObjectPropertyName")
private var _Speed15x: ImageVector? = null
