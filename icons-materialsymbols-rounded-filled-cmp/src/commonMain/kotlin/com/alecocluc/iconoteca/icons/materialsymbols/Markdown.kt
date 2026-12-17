package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Markdown: ImageVector
    get() {
        if (_Markdown != null) {
            return _Markdown!!
        }
        _Markdown = ImageVector.Builder(
            name = "Markdown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 485f)
                lineTo(583f, 458f)
                quadTo(574f, 449f, 562f, 449.5f)
                quadTo(550f, 450f, 541f, 459f)
                quadTo(532f, 468f, 532f, 480f)
                quadTo(532f, 492f, 541f, 501f)
                lineTo(619f, 579f)
                quadTo(628f, 588f, 640f, 588f)
                quadTo(652f, 588f, 661f, 579f)
                lineTo(739f, 501f)
                quadTo(748f, 492f, 748f, 480f)
                quadTo(748f, 468f, 739f, 459f)
                quadTo(730f, 450f, 717.5f, 450f)
                quadTo(705f, 450f, 696f, 459f)
                lineTo(670f, 485f)
                lineTo(670f, 390f)
                quadTo(670f, 377f, 661.5f, 368.5f)
                quadTo(653f, 360f, 640f, 360f)
                quadTo(627f, 360f, 618.5f, 368.5f)
                quadTo(610f, 377f, 610f, 390f)
                lineTo(610f, 485f)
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
                moveTo(269f, 410f)
                lineTo(322f, 410f)
                lineTo(322f, 512f)
                quadTo(322f, 523f, 329f, 530f)
                quadTo(336f, 537f, 347f, 537f)
                quadTo(358f, 537f, 365f, 530f)
                quadTo(372f, 523f, 372f, 512f)
                lineTo(372f, 410f)
                lineTo(432f, 410f)
                lineTo(432f, 575f)
                quadTo(432f, 586f, 439f, 593f)
                quadTo(446f, 600f, 457f, 600f)
                quadTo(468f, 600f, 475f, 593f)
                quadTo(482f, 586f, 482f, 575f)
                lineTo(482f, 400f)
                quadTo(482f, 386f, 469f, 373f)
                quadTo(456f, 360f, 442f, 360f)
                lineTo(259f, 360f)
                quadTo(245f, 360f, 232f, 373f)
                quadTo(219f, 386f, 219f, 400f)
                lineTo(219f, 575f)
                quadTo(219f, 586f, 226f, 593f)
                quadTo(233f, 600f, 244f, 600f)
                quadTo(255f, 600f, 262f, 593f)
                quadTo(269f, 586f, 269f, 575f)
                lineTo(269f, 410f)
                close()
            }
        }.build()
        return _Markdown!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown: ImageVector? = null
