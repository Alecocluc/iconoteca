package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ComputerCancel: ImageVector
    get() {
        if (_ComputerCancel != null) {
            return _ComputerCancel!!
        }
        _ComputerCancel = ImageVector.Builder(
            name = "ComputerCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 462f)
                lineTo(581f, 563f)
                quadTo(590f, 572f, 602f, 572f)
                quadTo(614f, 572f, 623f, 563f)
                quadTo(632f, 554f, 632f, 542f)
                quadTo(632f, 530f, 623f, 521f)
                lineTo(522f, 420f)
                lineTo(623f, 319f)
                quadTo(632f, 310f, 632f, 298f)
                quadTo(632f, 286f, 623f, 277f)
                quadTo(614f, 268f, 602f, 268f)
                quadTo(590f, 268f, 581f, 277f)
                lineTo(480f, 378f)
                lineTo(379f, 277f)
                quadTo(370f, 268f, 358f, 268f)
                quadTo(346f, 268f, 337f, 277f)
                quadTo(328f, 286f, 328f, 298f)
                quadTo(328f, 310f, 337f, 319f)
                lineTo(438f, 420f)
                lineTo(337f, 521f)
                quadTo(328f, 530f, 328f, 542f)
                quadTo(328f, 554f, 337f, 563f)
                quadTo(346f, 572f, 358f, 572f)
                quadTo(370f, 572f, 379f, 563f)
                lineTo(480f, 462f)
                close()
                moveTo(70f, 840f)
                quadTo(57f, 840f, 48.5f, 831.5f)
                quadTo(40f, 823f, 40f, 810f)
                quadTo(40f, 797f, 48.5f, 788.5f)
                quadTo(57f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(903f, 780f, 911.5f, 788.5f)
                quadTo(920f, 797f, 920f, 810f)
                quadTo(920f, 823f, 911.5f, 831.5f)
                quadTo(903f, 840f, 890f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
            }
        }.build()
        return _ComputerCancel!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerCancel: ImageVector? = null
