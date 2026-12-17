package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 310f)
                quadTo(160f, 255f, 194f, 214.5f)
                quadTo(228f, 174f, 280f, 164f)
                lineTo(280f, 80f)
                lineTo(380f, 80f)
                lineTo(380f, 160f)
                lineTo(580f, 160f)
                lineTo(580f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 164f)
                quadTo(732f, 174f, 766f, 214.5f)
                quadTo(800f, 255f, 800f, 310f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(620f, 630f)
                lineTo(680f, 630f)
                lineTo(680f, 490f)
                lineTo(280f, 490f)
                lineTo(280f, 550f)
                lineTo(620f, 550f)
                lineTo(620f, 630f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
