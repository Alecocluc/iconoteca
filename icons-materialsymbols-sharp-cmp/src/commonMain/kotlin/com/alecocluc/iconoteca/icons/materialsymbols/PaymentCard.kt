package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PaymentCard: ImageVector
    get() {
        if (_PaymentCard != null) {
            return _PaymentCard!!
        }
        _PaymentCard = ImageVector.Builder(
            name = "PaymentCard",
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
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(220f, 660f)
                lineTo(575f, 660f)
                lineTo(381f, 300f)
                lineTo(220f, 300f)
                lineTo(220f, 660f)
                close()
                moveTo(540f, 405f)
                lineTo(740f, 405f)
                lineTo(740f, 300f)
                lineTo(540f, 300f)
                lineTo(540f, 405f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _PaymentCard!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentCard: ImageVector? = null
