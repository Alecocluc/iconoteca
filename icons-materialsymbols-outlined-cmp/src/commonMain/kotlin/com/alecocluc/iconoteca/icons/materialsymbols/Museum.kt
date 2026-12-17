package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Museum: ImageVector
    get() {
        if (_Museum != null) {
            return _Museum!!
        }
        _Museum = ImageVector.Builder(
            name = "Museum",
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
                lineTo(163f, 820f)
                lineTo(163f, 409f)
                lineTo(80f, 409f)
                lineTo(80f, 362f)
                lineTo(480f, 80f)
                lineTo(880f, 362f)
                lineTo(880f, 409f)
                lineTo(798f, 409f)
                lineTo(798f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(223f, 820f)
                lineTo(738f, 820f)
                lineTo(223f, 820f)
                close()
                moveTo(324f, 719f)
                lineTo(384f, 719f)
                lineTo(384f, 535f)
                lineTo(480f, 680f)
                lineTo(577f, 535f)
                lineTo(577f, 719f)
                lineTo(637f, 719f)
                lineTo(637f, 445f)
                lineTo(572f, 445f)
                lineTo(480f, 585f)
                lineTo(388f, 445f)
                lineTo(324f, 445f)
                lineTo(324f, 719f)
                close()
                moveTo(738f, 820f)
                lineTo(738f, 335f)
                lineTo(480f, 154f)
                lineTo(223f, 335f)
                lineTo(223f, 820f)
                lineTo(738f, 820f)
                close()
            }
        }.build()
        return _Museum!!
    }

@Suppress("ObjectPropertyName")
private var _Museum: ImageVector? = null
