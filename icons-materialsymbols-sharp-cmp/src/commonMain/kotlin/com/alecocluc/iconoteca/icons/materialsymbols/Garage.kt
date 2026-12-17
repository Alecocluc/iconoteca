package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Garage: ImageVector
    get() {
        if (_Garage != null) {
            return _Garage!!
        }
        _Garage = ImageVector.Builder(
            name = "Garage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 880f)
                lineTo(81f, 80f)
                lineTo(881f, 80f)
                lineTo(881f, 880f)
                lineTo(81f, 880f)
                close()
                moveTo(141f, 820f)
                lineTo(821f, 820f)
                lineTo(821f, 140f)
                lineTo(141f, 140f)
                lineTo(141f, 820f)
                close()
                moveTo(304.5f, 558.32f)
                quadTo(296f, 549.65f, 296f, 536.82f)
                quadTo(296f, 524f, 304.68f, 515.5f)
                quadTo(313.35f, 507f, 326.18f, 507f)
                quadTo(339f, 507f, 347.5f, 515.68f)
                quadTo(356f, 524.35f, 356f, 537.18f)
                quadTo(356f, 550f, 347.32f, 558.5f)
                quadTo(338.65f, 567f, 325.82f, 567f)
                quadTo(313f, 567f, 304.5f, 558.32f)
                close()
                moveTo(614.5f, 558.32f)
                quadTo(606f, 549.65f, 606f, 536.82f)
                quadTo(606f, 524f, 614.68f, 515.5f)
                quadTo(623.35f, 507f, 636.18f, 507f)
                quadTo(649f, 507f, 657.5f, 515.68f)
                quadTo(666f, 524.35f, 666f, 537.18f)
                quadTo(666f, 550f, 657.32f, 558.5f)
                quadTo(648.65f, 567f, 635.82f, 567f)
                quadTo(623f, 567f, 614.5f, 558.32f)
                close()
                moveTo(201f, 454f)
                lineTo(201f, 750f)
                lineTo(261f, 750f)
                lineTo(261f, 662f)
                lineTo(701f, 662f)
                lineTo(701f, 750f)
                lineTo(761f, 750f)
                lineTo(761f, 454f)
                lineTo(684f, 230f)
                lineTo(278f, 230f)
                lineTo(201f, 454f)
                close()
                moveTo(278f, 412f)
                lineTo(318f, 290f)
                lineTo(644f, 290f)
                lineTo(685f, 412f)
                lineTo(278f, 412f)
                close()
                moveTo(141f, 140f)
                lineTo(141f, 820f)
                lineTo(141f, 140f)
                close()
                moveTo(261f, 602f)
                lineTo(261f, 472f)
                lineTo(701f, 472f)
                lineTo(701f, 602f)
                lineTo(261f, 602f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
