package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Living: ImageVector
    get() {
        if (_Living != null) {
            return _Living!!
        }
        _Living = ImageVector.Builder(
            name = "Living",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
                moveTo(197f, 719f)
                lineTo(763f, 719f)
                lineTo(763f, 408f)
                lineTo(709f, 408f)
                lineTo(709f, 249f)
                lineTo(251f, 249f)
                lineTo(251f, 408f)
                lineTo(197f, 408f)
                lineTo(197f, 719f)
                close()
                moveTo(247f, 669f)
                lineTo(247f, 447f)
                lineTo(331f, 447f)
                lineTo(331f, 578f)
                lineTo(629f, 578f)
                lineTo(629f, 447f)
                lineTo(713f, 447f)
                lineTo(713f, 669f)
                lineTo(247f, 669f)
                close()
                moveTo(381f, 528f)
                lineTo(381f, 403f)
                lineTo(301f, 403f)
                lineTo(301f, 299f)
                lineTo(659f, 299f)
                lineTo(659f, 403f)
                lineTo(579f, 403f)
                lineTo(579f, 528f)
                lineTo(381f, 528f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _Living!!
    }

@Suppress("ObjectPropertyName")
private var _Living: ImageVector? = null
