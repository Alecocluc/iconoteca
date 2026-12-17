package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Backpack: ImageVector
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
                moveTo(160f, 880f)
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
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 310f)
                quadTo(740f, 272f, 714f, 246f)
                quadTo(688f, 220f, 650f, 220f)
                lineTo(310f, 220f)
                quadTo(273f, 220f, 246.5f, 246f)
                quadTo(220f, 272f, 220f, 310f)
                lineTo(220f, 820f)
                close()
                moveTo(620f, 630f)
                lineTo(680f, 630f)
                lineTo(680f, 490f)
                lineTo(280f, 490f)
                lineTo(280f, 550f)
                lineTo(620f, 550f)
                lineTo(620f, 630f)
                close()
                moveTo(480f, 520f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
