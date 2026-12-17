package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ComputerCancel: ImageVector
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
                quadTo(589.8f, 572f, 601.9f, 572f)
                quadTo(614f, 572f, 623f, 563.16f)
                quadTo(632f, 554.32f, 632f, 542.16f)
                quadTo(632f, 530f, 623f, 521f)
                lineTo(522f, 420f)
                lineTo(623f, 319f)
                quadTo(632f, 310.2f, 632f, 298.1f)
                quadTo(632f, 286f, 623.16f, 277f)
                quadTo(614.32f, 268f, 602.16f, 268f)
                quadTo(590f, 268f, 581f, 277f)
                lineTo(480f, 378f)
                lineTo(379f, 277f)
                quadTo(370.2f, 268f, 358.1f, 268f)
                quadTo(346f, 268f, 337f, 276.84f)
                quadTo(328f, 285.68f, 328f, 297.84f)
                quadTo(328f, 310f, 337f, 319f)
                lineTo(438f, 420f)
                lineTo(337f, 521f)
                quadTo(328f, 529.8f, 328f, 541.9f)
                quadTo(328f, 554f, 336.84f, 563f)
                quadTo(345.68f, 572f, 357.84f, 572f)
                quadTo(370f, 572f, 379f, 563f)
                lineTo(480f, 462f)
                close()
                moveTo(70f, 840f)
                quadTo(57.25f, 840f, 48.63f, 831.32f)
                quadTo(40f, 822.65f, 40f, 809.82f)
                quadTo(40f, 797f, 48.63f, 788.5f)
                quadTo(57.25f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(902.75f, 780f, 911.38f, 788.68f)
                quadTo(920f, 797.35f, 920f, 810.18f)
                quadTo(920f, 823f, 911.38f, 831.5f)
                quadTo(902.75f, 840f, 890f, 840f)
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
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ComputerCancel!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerCancel: ImageVector? = null
