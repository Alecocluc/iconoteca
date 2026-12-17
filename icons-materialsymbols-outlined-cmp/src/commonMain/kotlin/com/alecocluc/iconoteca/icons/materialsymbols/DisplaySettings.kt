package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DisplaySettings: ImageVector
    get() {
        if (_DisplaySettings != null) {
            return _DisplaySettings!!
        }
        _DisplaySettings = ImageVector.Builder(
            name = "DisplaySettings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 590f)
                lineTo(340f, 590f)
                lineTo(340f, 450f)
                lineTo(300f, 450f)
                lineTo(300f, 500f)
                lineTo(240f, 500f)
                lineTo(240f, 540f)
                lineTo(300f, 540f)
                lineTo(300f, 590f)
                close()
                moveTo(400f, 540f)
                lineTo(720f, 540f)
                lineTo(720f, 500f)
                lineTo(400f, 500f)
                lineTo(400f, 540f)
                close()
                moveTo(620f, 430f)
                lineTo(660f, 430f)
                lineTo(660f, 380f)
                lineTo(720f, 380f)
                lineTo(720f, 340f)
                lineTo(660f, 340f)
                lineTo(660f, 290f)
                lineTo(620f, 290f)
                lineTo(620f, 430f)
                close()
                moveTo(240f, 380f)
                lineTo(560f, 380f)
                lineTo(560f, 340f)
                lineTo(240f, 340f)
                lineTo(240f, 380f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _DisplaySettings!!
    }

@Suppress("ObjectPropertyName")
private var _DisplaySettings: ImageVector? = null
