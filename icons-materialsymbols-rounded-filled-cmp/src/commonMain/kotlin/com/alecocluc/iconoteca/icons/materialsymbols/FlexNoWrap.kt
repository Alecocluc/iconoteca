package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlexNoWrap: ImageVector
    get() {
        if (_FlexNoWrap != null) {
            return _FlexNoWrap!!
        }
        _FlexNoWrap = ImageVector.Builder(
            name = "FlexNoWrap",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 650f)
                lineTo(40f, 310f)
                quadTo(40f, 297.25f, 48.63f, 288.62f)
                quadTo(57.25f, 280f, 70f, 280f)
                lineTo(250f, 280f)
                quadTo(262.75f, 280f, 271.38f, 288.62f)
                quadTo(280f, 297.25f, 280f, 310f)
                lineTo(280f, 650f)
                quadTo(280f, 662.75f, 271.38f, 671.37f)
                quadTo(262.75f, 680f, 250f, 680f)
                lineTo(70f, 680f)
                quadTo(57.25f, 680f, 48.63f, 671.37f)
                quadTo(40f, 662.75f, 40f, 650f)
                close()
                moveTo(360f, 650f)
                lineTo(360f, 310f)
                quadTo(360f, 297.25f, 368.63f, 288.62f)
                quadTo(377.25f, 280f, 390f, 280f)
                lineTo(570f, 280f)
                quadTo(582.75f, 280f, 591.38f, 288.62f)
                quadTo(600f, 297.25f, 600f, 310f)
                lineTo(600f, 650f)
                quadTo(600f, 662.75f, 591.38f, 671.37f)
                quadTo(582.75f, 680f, 570f, 680f)
                lineTo(390f, 680f)
                quadTo(377.25f, 680f, 368.63f, 671.37f)
                quadTo(360f, 662.75f, 360f, 650f)
                close()
                moveTo(680f, 650f)
                lineTo(680f, 310f)
                quadTo(680f, 297.25f, 688.63f, 288.62f)
                quadTo(697.25f, 280f, 710f, 280f)
                lineTo(890f, 280f)
                quadTo(902.75f, 280f, 911.38f, 288.62f)
                quadTo(920f, 297.25f, 920f, 310f)
                lineTo(920f, 650f)
                quadTo(920f, 662.75f, 911.38f, 671.37f)
                quadTo(902.75f, 680f, 890f, 680f)
                lineTo(710f, 680f)
                quadTo(697.25f, 680f, 688.63f, 671.37f)
                quadTo(680f, 662.75f, 680f, 650f)
                close()
                moveTo(100f, 620f)
                lineTo(220f, 620f)
                lineTo(220f, 340f)
                lineTo(100f, 340f)
                lineTo(100f, 620f)
                close()
                moveTo(740f, 620f)
                lineTo(860f, 620f)
                lineTo(860f, 340f)
                lineTo(740f, 340f)
                lineTo(740f, 620f)
                close()
            }
        }.build()
        return _FlexNoWrap!!
    }

@Suppress("ObjectPropertyName")
private var _FlexNoWrap: ImageVector? = null
