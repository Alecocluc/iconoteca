package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ResponsiveLayout: ImageVector
    get() {
        if (_ResponsiveLayout != null) {
            return _ResponsiveLayout!!
        }
        _ResponsiveLayout = ImageVector.Builder(
            name = "ResponsiveLayout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 780f)
                lineTo(120f, 395f)
                quadTo(120f, 370.25f, 137.63f, 352.62f)
                quadTo(155.25f, 335f, 180f, 335f)
                lineTo(335f, 335f)
                lineTo(335f, 180f)
                quadTo(335f, 155.25f, 352.63f, 137.62f)
                quadTo(370.25f, 120f, 395f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                close()
                moveTo(625f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(395f, 180f)
                lineTo(395f, 335f)
                lineTo(565f, 335f)
                quadTo(589.75f, 335f, 607.38f, 352.62f)
                quadTo(625f, 370.25f, 625f, 395f)
                lineTo(625f, 780f)
                close()
                moveTo(395f, 780f)
                lineTo(565f, 780f)
                lineTo(565f, 395f)
                lineTo(395f, 395f)
                lineTo(395f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(335f, 780f)
                lineTo(335f, 395f)
                lineTo(180f, 395f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _ResponsiveLayout!!
    }

@Suppress("ObjectPropertyName")
private var _ResponsiveLayout: ImageVector? = null
