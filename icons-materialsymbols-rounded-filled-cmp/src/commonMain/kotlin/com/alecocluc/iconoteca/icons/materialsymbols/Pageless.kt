package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Pageless: ImageVector
    get() {
        if (_Pageless != null) {
            return _Pageless!!
        }
        _Pageless = ImageVector.Builder(
            name = "Pageless",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 880f)
                lineTo(100f, 880f)
                quadTo(75.25f, 880f, 57.63f, 862.37f)
                quadTo(40f, 844.75f, 40f, 820f)
                lineTo(40f, 580f)
                quadTo(40f, 567.25f, 48.68f, 558.62f)
                quadTo(57.35f, 550f, 70.18f, 550f)
                quadTo(83f, 550f, 91.5f, 558.62f)
                quadTo(100f, 567.25f, 100f, 580f)
                lineTo(100f, 820f)
                lineTo(380f, 820f)
                quadTo(392.75f, 820f, 401.38f, 828.68f)
                quadTo(410f, 837.35f, 410f, 850.18f)
                quadTo(410f, 863f, 401.38f, 871.5f)
                quadTo(392.75f, 880f, 380f, 880f)
                close()
                moveTo(580f, 820f)
                lineTo(860f, 820f)
                lineTo(860f, 580f)
                quadTo(860f, 567.25f, 868.68f, 558.62f)
                quadTo(877.35f, 550f, 890.18f, 550f)
                quadTo(903f, 550f, 911.5f, 558.62f)
                quadTo(920f, 567.25f, 920f, 580f)
                lineTo(920f, 820f)
                quadTo(920f, 844.75f, 902.38f, 862.37f)
                quadTo(884.75f, 880f, 860f, 880f)
                lineTo(580f, 880f)
                quadTo(567.25f, 880f, 558.63f, 871.32f)
                quadTo(550f, 862.65f, 550f, 849.82f)
                quadTo(550f, 837f, 558.63f, 828.5f)
                quadTo(567.25f, 820f, 580f, 820f)
                close()
                moveTo(40f, 380f)
                lineTo(40f, 140f)
                quadTo(40f, 115.25f, 57.63f, 97.62f)
                quadTo(75.25f, 80f, 100f, 80f)
                lineTo(380f, 80f)
                quadTo(392.75f, 80f, 401.38f, 88.68f)
                quadTo(410f, 97.35f, 410f, 110.18f)
                quadTo(410f, 123f, 401.38f, 131.5f)
                quadTo(392.75f, 140f, 380f, 140f)
                lineTo(100f, 140f)
                lineTo(100f, 380f)
                quadTo(100f, 392.75f, 91.32f, 401.37f)
                quadTo(82.65f, 410f, 69.82f, 410f)
                quadTo(57f, 410f, 48.5f, 401.37f)
                quadTo(40f, 392.75f, 40f, 380f)
                close()
                moveTo(860f, 380f)
                lineTo(860f, 140f)
                lineTo(580f, 140f)
                quadTo(567.25f, 140f, 558.63f, 131.32f)
                quadTo(550f, 122.65f, 550f, 109.82f)
                quadTo(550f, 97f, 558.63f, 88.5f)
                quadTo(567.25f, 80f, 580f, 80f)
                lineTo(860f, 80f)
                quadTo(884.75f, 80f, 902.38f, 97.62f)
                quadTo(920f, 115.25f, 920f, 140f)
                lineTo(920f, 380f)
                quadTo(920f, 392.75f, 911.32f, 401.37f)
                quadTo(902.65f, 410f, 889.82f, 410f)
                quadTo(877f, 410f, 868.5f, 401.37f)
                quadTo(860f, 392.75f, 860f, 380f)
                close()
            }
        }.build()
        return _Pageless!!
    }

@Suppress("ObjectPropertyName")
private var _Pageless: ImageVector? = null
