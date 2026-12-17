package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EcgHeart: ImageVector
    get() {
        if (_EcgHeart != null) {
            return _EcgHeart!!
        }
        _EcgHeart = ImageVector.Builder(
            name = "EcgHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(645f, 120f)
                quadTo(745f, 120f, 812.5f, 194f)
                quadTo(880f, 268f, 880f, 370f)
                quadTo(880f, 390f, 877f, 399.5f)
                quadTo(874f, 409f, 868f, 450f)
                lineTo(621f, 450f)
                lineTo(539f, 344f)
                lineTo(495f, 344f)
                lineTo(423f, 561f)
                lineTo(356f, 450f)
                lineTo(92f, 450f)
                quadTo(86f, 410f, 83f, 400.5f)
                quadTo(80f, 391f, 80f, 371f)
                quadTo(80f, 268f, 147f, 194f)
                quadTo(214f, 120f, 314f, 120f)
                quadTo(362f, 120f, 404.5f, 139f)
                quadTo(447f, 158f, 480f, 192f)
                quadTo(512f, 158f, 554.5f, 139f)
                quadTo(597f, 120f, 645f, 120f)
                close()
                moveTo(479f, 878f)
                lineTo(148f, 545f)
                quadTo(140f, 537f, 133f, 528.5f)
                quadTo(126f, 520f, 120f, 510f)
                lineTo(319f, 510f)
                lineTo(409f, 644f)
                lineTo(460f, 644f)
                lineTo(530f, 427f)
                lineTo(586f, 510f)
                lineTo(839f, 510f)
                quadTo(833f, 519f, 826.5f, 527.5f)
                quadTo(820f, 536f, 812f, 544f)
                lineTo(479f, 878f)
                close()
            }
        }.build()
        return _EcgHeart!!
    }

@Suppress("ObjectPropertyName")
private var _EcgHeart: ImageVector? = null
