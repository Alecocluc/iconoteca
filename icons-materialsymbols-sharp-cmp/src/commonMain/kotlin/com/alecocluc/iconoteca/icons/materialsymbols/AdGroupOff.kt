package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AdGroupOff: ImageVector
    get() {
        if (_AdGroupOff != null) {
            return _AdGroupOff!!
        }
        _AdGroupOff = ImageVector.Builder(
            name = "AdGroupOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(831f, 759f)
                lineTo(772f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 200f)
                lineTo(272f, 200f)
                lineTo(201f, 129f)
                lineTo(201f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 759f)
                lineTo(831f, 759f)
                close()
                moveTo(834f, 931f)
                lineTo(663f, 760f)
                lineTo(200f, 760f)
                lineTo(200f, 297f)
                lineTo(29f, 126f)
                lineTo(71f, 84f)
                lineTo(876f, 889f)
                lineTo(834f, 931f)
                close()
                moveTo(260f, 700f)
                lineTo(603f, 700f)
                lineTo(260f, 357f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(433f, 531f)
                close()
                moveTo(519f, 447f)
                close()
            }
        }.build()
        return _AdGroupOff!!
    }

@Suppress("ObjectPropertyName")
private var _AdGroupOff: ImageVector? = null
