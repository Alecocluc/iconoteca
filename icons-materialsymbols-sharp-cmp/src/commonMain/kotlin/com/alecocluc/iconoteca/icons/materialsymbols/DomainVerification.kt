package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DomainVerification: ImageVector
    get() {
        if (_DomainVerification != null) {
            return _DomainVerification!!
        }
        _DomainVerification = ImageVector.Builder(
            name = "DomainVerification",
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
                lineTo(820f, 740f)
                lineTo(820f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(438f, 648f)
                lineTo(310f, 520f)
                lineTo(354f, 476f)
                lineTo(438f, 560f)
                lineTo(606f, 392f)
                lineTo(650f, 436f)
                lineTo(438f, 648f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _DomainVerification!!
    }

@Suppress("ObjectPropertyName")
private var _DomainVerification: ImageVector? = null
