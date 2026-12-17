package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignVerticalBottom: ImageVector
    get() {
        if (_AlignVerticalBottom != null) {
            return _AlignVerticalBottom!!
        }
        _AlignVerticalBottom = ImageVector.Builder(
            name = "AlignVerticalBottom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(290f, 720f)
                lineTo(290f, 80f)
                lineTo(390f, 80f)
                lineTo(390f, 720f)
                lineTo(290f, 720f)
                close()
                moveTo(570f, 720f)
                lineTo(570f, 320f)
                lineTo(670f, 320f)
                lineTo(670f, 720f)
                lineTo(570f, 720f)
                close()
            }
        }.build()
        return _AlignVerticalBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalBottom: ImageVector? = null
