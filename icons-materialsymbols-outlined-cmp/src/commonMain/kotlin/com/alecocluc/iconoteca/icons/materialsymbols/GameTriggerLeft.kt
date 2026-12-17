package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameTriggerLeft: ImageVector
    get() {
        if (_GameTriggerLeft != null) {
            return _GameTriggerLeft!!
        }
        _GameTriggerLeft = ImageVector.Builder(
            name = "GameTriggerLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(298f, 621f)
                lineTo(471f, 621f)
                lineTo(471f, 575f)
                lineTo(348f, 575f)
                lineTo(348f, 340f)
                lineTo(298f, 340f)
                lineTo(298f, 621f)
                close()
                moveTo(567f, 621f)
                lineTo(617f, 621f)
                lineTo(617f, 386f)
                lineTo(701f, 386f)
                lineTo(701f, 340f)
                lineTo(482f, 340f)
                lineTo(482f, 386f)
                lineTo(567f, 386f)
                lineTo(567f, 621f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 314f)
                quadTo(80f, 250.47f, 124.5f, 205.24f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205.24f)
                quadTo(880f, 250.47f, 880f, 314f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275.22f, 793f, 247.61f)
                quadTo(766f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194f, 220f, 167f, 247.61f)
                quadTo(140f, 275.22f, 140f, 314f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _GameTriggerLeft!!
    }

@Suppress("ObjectPropertyName")
private var _GameTriggerLeft: ImageVector? = null
