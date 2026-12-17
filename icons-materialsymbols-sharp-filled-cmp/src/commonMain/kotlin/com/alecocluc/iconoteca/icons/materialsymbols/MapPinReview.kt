package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MapPinReview: ImageVector
    get() {
        if (_MapPinReview != null) {
            return _MapPinReview!!
        }
        _MapPinReview = ImageVector.Builder(
            name = "MapPinReview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 840f)
                lineTo(246f, 840f)
                quadTo(217f, 813f, 180f, 775.5f)
                quadTo(143f, 738f, 111f, 694f)
                quadTo(85f, 657f, 67.5f, 617.5f)
                quadTo(50f, 578f, 50f, 537.85f)
                quadTo(50f, 444.18f, 111.5f, 381.09f)
                quadTo(173f, 318f, 264f, 318f)
                quadTo(355f, 318f, 416.5f, 381.09f)
                quadTo(478f, 444.18f, 478f, 537.85f)
                quadTo(478f, 578f, 460.5f, 617.5f)
                quadTo(443f, 657f, 417f, 694f)
                quadTo(385f, 739f, 347.5f, 776.5f)
                quadTo(310f, 814f, 281f, 840f)
                lineTo(880f, 840f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(264f, 601f)
                quadTo(294.42f, 601f, 315.71f, 579.71f)
                quadTo(337f, 558.42f, 337f, 528f)
                quadTo(337f, 497.58f, 315.71f, 476.29f)
                quadTo(294.42f, 455f, 264f, 455f)
                quadTo(233.58f, 455f, 212.29f, 476.29f)
                quadTo(191f, 497.58f, 191f, 528f)
                quadTo(191f, 558.42f, 212.29f, 579.71f)
                quadTo(233.58f, 601f, 264f, 601f)
                close()
                moveTo(590f, 706f)
                lineTo(528f, 606f)
                quadTo(532.62f, 589.15f, 535.31f, 572f)
                quadTo(538f, 554.85f, 538f, 538f)
                quadTo(538f, 513f, 534.5f, 489.5f)
                quadTo(531f, 466f, 523f, 444f)
                lineTo(604f, 396f)
                lineTo(685f, 445f)
                lineTo(663f, 353f)
                lineTo(735f, 290f)
                lineTo(640.24f, 282f)
                lineTo(603.62f, 195f)
                lineTo(567f, 282f)
                lineTo(405f, 296f)
                quadTo(387f, 285f, 367.5f, 277.5f)
                quadTo(348f, 270f, 327f, 265f)
                lineTo(327f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 592f)
                lineTo(661f, 592f)
                lineTo(590f, 706f)
                close()
            }
        }.build()
        return _MapPinReview!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinReview: ImageVector? = null
