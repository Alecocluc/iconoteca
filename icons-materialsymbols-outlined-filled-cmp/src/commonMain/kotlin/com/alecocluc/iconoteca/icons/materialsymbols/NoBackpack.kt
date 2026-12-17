package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NoBackpack: ImageVector
    get() {
        if (_NoBackpack != null) {
            return _NoBackpack!!
        }
        _NoBackpack = ImageVector.Builder(
            name = "NoBackpack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 595f)
                lineTo(800f, 715f)
                lineTo(800f, 310f)
                quadTo(800f, 256f, 766.5f, 214.5f)
                quadTo(733f, 173f, 680f, 164f)
                lineTo(680f, 80f)
                lineTo(580f, 80f)
                lineTo(580f, 160f)
                lineTo(380f, 160f)
                lineTo(380f, 80f)
                lineTo(280f, 80f)
                lineTo(280f, 164f)
                quadTo(274f, 165f, 268f, 167f)
                lineTo(256f, 171f)
                lineTo(575f, 490f)
                lineTo(680f, 490f)
                lineTo(680f, 595f)
                close()
                moveTo(813f, 899f)
                lineTo(689f, 774f)
                lineTo(774f, 774f)
                lineTo(800f, 800f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 310f)
                quadTo(160f, 280f, 171.5f, 252.5f)
                quadTo(183f, 225f, 204f, 204f)
                lineTo(221f, 221f)
                lineTo(221f, 307f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(280f, 550f)
                lineTo(464f, 550f)
                lineTo(402f, 490f)
                lineTo(280f, 490f)
                lineTo(280f, 550f)
                close()
            }
        }.build()
        return _NoBackpack!!
    }

@Suppress("ObjectPropertyName")
private var _NoBackpack: ImageVector? = null
