package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InstallDesktop: ImageVector
    get() {
        if (_InstallDesktop != null) {
            return _InstallDesktop!!
        }
        _InstallDesktop = ImageVector.Builder(
            name = "InstallDesktop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(500f, 120f)
                lineTo(500f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 560f)
                lineTo(880f, 560f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(680f, 546f)
                lineTo(494f, 360f)
                lineTo(536f, 318f)
                lineTo(650f, 432f)
                lineTo(650f, 120f)
                lineTo(710f, 120f)
                lineTo(710f, 432f)
                lineTo(824f, 318f)
                lineTo(866f, 360f)
                lineTo(680f, 546f)
                close()
            }
        }.build()
        return _InstallDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _InstallDesktop: ImageVector? = null
