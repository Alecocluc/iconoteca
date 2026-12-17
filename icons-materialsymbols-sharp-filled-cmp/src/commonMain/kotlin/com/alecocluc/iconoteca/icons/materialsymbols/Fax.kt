package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Fax: ImageVector
    get() {
        if (_Fax != null) {
            return _Fax!!
        }
        _Fax = ImageVector.Builder(
            name = "Fax",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 800f)
                lineTo(320f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 800f)
                lineTo(320f, 800f)
                close()
                moveTo(80f, 840f)
                lineTo(290f, 840f)
                lineTo(290f, 320f)
                lineTo(80f, 320f)
                lineTo(80f, 840f)
                close()
                moveTo(380f, 360f)
                lineTo(660f, 360f)
                lineTo(660f, 220f)
                lineTo(380f, 220f)
                lineTo(380f, 360f)
                close()
                moveTo(410f, 680f)
                lineTo(550f, 680f)
                lineTo(550f, 480f)
                lineTo(410f, 480f)
                lineTo(410f, 680f)
                close()
                moveTo(590f, 560f)
                lineTo(670f, 560f)
                lineTo(670f, 480f)
                lineTo(590f, 480f)
                lineTo(590f, 560f)
                close()
                moveTo(710f, 560f)
                lineTo(790f, 560f)
                lineTo(790f, 480f)
                lineTo(710f, 480f)
                lineTo(710f, 560f)
                close()
                moveTo(590f, 680f)
                lineTo(670f, 680f)
                lineTo(670f, 600f)
                lineTo(590f, 600f)
                lineTo(590f, 680f)
                close()
                moveTo(710f, 680f)
                lineTo(790f, 680f)
                lineTo(790f, 600f)
                lineTo(710f, 600f)
                lineTo(710f, 680f)
                close()
            }
        }.build()
        return _Fax!!
    }

@Suppress("ObjectPropertyName")
private var _Fax: ImageVector? = null
