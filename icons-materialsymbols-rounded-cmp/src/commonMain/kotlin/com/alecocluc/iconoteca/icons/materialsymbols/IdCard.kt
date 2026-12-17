package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.IdCard: ImageVector
    get() {
        if (_IdCard != null) {
            return _IdCard!!
        }
        _IdCard = ImageVector.Builder(
            name = "IdCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 510f)
                quadTo(742.75f, 510f, 751.38f, 501.32f)
                quadTo(760f, 492.65f, 760f, 479.82f)
                quadTo(760f, 467f, 751.38f, 458.5f)
                quadTo(742.75f, 450f, 730f, 450f)
                lineTo(610f, 450f)
                quadTo(597.25f, 450f, 588.63f, 458.68f)
                quadTo(580f, 467.35f, 580f, 480.18f)
                quadTo(580f, 493f, 588.63f, 501.5f)
                quadTo(597.25f, 510f, 610f, 510f)
                lineTo(730f, 510f)
                close()
                moveTo(730f, 390f)
                quadTo(742.75f, 390f, 751.38f, 381.32f)
                quadTo(760f, 372.65f, 760f, 359.82f)
                quadTo(760f, 347f, 751.38f, 338.5f)
                quadTo(742.75f, 330f, 730f, 330f)
                lineTo(610f, 330f)
                quadTo(597.25f, 330f, 588.63f, 338.68f)
                quadTo(580f, 347.35f, 580f, 360.18f)
                quadTo(580f, 373f, 588.63f, 381.5f)
                quadTo(597.25f, 390f, 610f, 390f)
                lineTo(730f, 390f)
                close()
                moveTo(360f, 526f)
                quadTo(322f, 526f, 293.36f, 532.5f)
                quadTo(264.73f, 539f, 243f, 553f)
                quadTo(223f, 564f, 212f, 581.13f)
                quadTo(201f, 598.27f, 201f, 618f)
                quadTo(201f, 627.43f, 207.68f, 633.71f)
                quadTo(214.35f, 640f, 224f, 640f)
                lineTo(496f, 640f)
                quadTo(505.65f, 640f, 512.32f, 633.48f)
                quadTo(519f, 626.97f, 519f, 617f)
                quadTo(519f, 599.31f, 508.5f, 582.65f)
                quadTo(498f, 566f, 478f, 553f)
                quadTo(456f, 539f, 427f, 532.5f)
                quadTo(398f, 526f, 360f, 526f)
                close()
                moveTo(411.5f, 444.58f)
                quadTo(433f, 423.16f, 433f, 393.08f)
                quadTo(433f, 363f, 411.58f, 341.5f)
                quadTo(390.16f, 320f, 360.08f, 320f)
                quadTo(330f, 320f, 308.5f, 341.42f)
                quadTo(287f, 362.84f, 287f, 392.92f)
                quadTo(287f, 423f, 308.42f, 444.5f)
                quadTo(329.84f, 466f, 359.92f, 466f)
                quadTo(390f, 466f, 411.5f, 444.58f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _IdCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdCard: ImageVector? = null
