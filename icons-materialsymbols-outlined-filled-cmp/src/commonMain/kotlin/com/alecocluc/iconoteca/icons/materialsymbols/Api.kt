package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Api: ImageVector
    get() {
        if (_Api != null) {
            return _Api!!
        }
        _Api = ImageVector.Builder(
            name = "Api",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 585f)
                lineTo(375f, 480f)
                lineTo(480f, 375f)
                lineTo(585f, 480f)
                lineTo(480f, 585f)
                close()
                moveTo(395f, 291f)
                lineTo(312f, 208f)
                lineTo(480f, 40f)
                lineTo(648f, 208f)
                lineTo(565f, 291f)
                lineTo(480f, 206f)
                lineTo(395f, 291f)
                close()
                moveTo(208f, 648f)
                lineTo(40f, 480f)
                lineTo(208f, 312f)
                lineTo(291f, 395f)
                lineTo(206f, 480f)
                lineTo(291f, 565f)
                lineTo(208f, 648f)
                close()
                moveTo(752f, 648f)
                lineTo(669f, 565f)
                lineTo(754f, 480f)
                lineTo(669f, 395f)
                lineTo(752f, 312f)
                lineTo(920f, 480f)
                lineTo(752f, 648f)
                close()
                moveTo(480f, 920f)
                lineTo(312f, 752f)
                lineTo(395f, 669f)
                lineTo(480f, 754f)
                lineTo(565f, 669f)
                lineTo(648f, 752f)
                lineTo(480f, 920f)
                close()
            }
        }.build()
        return _Api!!
    }

@Suppress("ObjectPropertyName")
private var _Api: ImageVector? = null
