package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Web: ImageVector
    get() {
        if (_Web != null) {
            return _Web!!
        }
        _Web = ImageVector.Builder(
            name = "Web",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(601f, 740f)
                lineTo(601f, 577f)
                lineTo(140f, 577f)
                lineTo(140f, 740f)
                close()
                moveTo(661f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 354f)
                lineTo(661f, 354f)
                lineTo(661f, 740f)
                close()
                moveTo(140f, 517f)
                lineTo(601f, 517f)
                lineTo(601f, 354f)
                lineTo(140f, 354f)
                lineTo(140f, 517f)
                close()
            }
        }.build()
        return _Web!!
    }

@Suppress("ObjectPropertyName")
private var _Web: ImageVector? = null
