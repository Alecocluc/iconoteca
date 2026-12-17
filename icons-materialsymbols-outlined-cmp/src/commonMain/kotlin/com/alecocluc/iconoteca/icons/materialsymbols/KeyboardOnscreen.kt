package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.KeyboardOnscreen: ImageVector
    get() {
        if (_KeyboardOnscreen != null) {
            return _KeyboardOnscreen!!
        }
        _KeyboardOnscreen = ImageVector.Builder(
            name = "KeyboardOnscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 675f)
                lineTo(660f, 675f)
                lineTo(660f, 615f)
                lineTo(300f, 615f)
                lineTo(300f, 675f)
                close()
                moveTo(203f, 550f)
                lineTo(263f, 550f)
                lineTo(263f, 490f)
                lineTo(203f, 490f)
                lineTo(203f, 550f)
                close()
                moveTo(327f, 550f)
                lineTo(387f, 550f)
                lineTo(387f, 490f)
                lineTo(327f, 490f)
                lineTo(327f, 550f)
                close()
                moveTo(450f, 550f)
                lineTo(510f, 550f)
                lineTo(510f, 490f)
                lineTo(450f, 490f)
                lineTo(450f, 550f)
                close()
                moveTo(574f, 550f)
                lineTo(634f, 550f)
                lineTo(634f, 490f)
                lineTo(574f, 490f)
                lineTo(574f, 550f)
                close()
                moveTo(697f, 550f)
                lineTo(757f, 550f)
                lineTo(757f, 490f)
                lineTo(697f, 490f)
                lineTo(697f, 550f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 365f)
                lineTo(820f, 365f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 365f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 425f)
                lineTo(140f, 425f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 425f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _KeyboardOnscreen!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOnscreen: ImageVector? = null
