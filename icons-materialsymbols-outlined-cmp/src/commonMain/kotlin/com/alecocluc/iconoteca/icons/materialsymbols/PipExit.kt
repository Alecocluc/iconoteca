package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PipExit: ImageVector
    get() {
        if (_PipExit != null) {
            return _PipExit!!
        }
        _PipExit = ImageVector.Builder(
            name = "PipExit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 440f)
                lineTo(140f, 440f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(440f, 220f)
                lineTo(440f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(697f, 660f)
                lineTo(740f, 617f)
                lineTo(589f, 467f)
                lineTo(707f, 467f)
                lineTo(707f, 407f)
                lineTo(487f, 407f)
                lineTo(487f, 627f)
                lineTo(547f, 627f)
                lineTo(547f, 510f)
                lineTo(697f, 660f)
                close()
                moveTo(80f, 380f)
                lineTo(80f, 160f)
                lineTo(380f, 160f)
                lineTo(380f, 380f)
                lineTo(80f, 380f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _PipExit!!
    }

@Suppress("ObjectPropertyName")
private var _PipExit: ImageVector? = null
