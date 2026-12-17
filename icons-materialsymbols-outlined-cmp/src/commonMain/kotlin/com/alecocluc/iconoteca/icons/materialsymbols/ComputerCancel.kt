package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ComputerCancel: ImageVector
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
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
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
                moveTo(358f, 584f)
                lineTo(480f, 462f)
                lineTo(602f, 584f)
                lineTo(644f, 542f)
                lineTo(522f, 420f)
                lineTo(644f, 298f)
                lineTo(602f, 256f)
                lineTo(480f, 378f)
                lineTo(358f, 256f)
                lineTo(316f, 298f)
                lineTo(438f, 420f)
                lineTo(316f, 542f)
                lineTo(358f, 584f)
                close()
            }
        }.build()
        return _ComputerCancel!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerCancel: ImageVector? = null
