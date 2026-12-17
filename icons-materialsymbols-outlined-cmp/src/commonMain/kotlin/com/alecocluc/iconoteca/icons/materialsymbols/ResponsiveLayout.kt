package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ResponsiveLayout: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 335f)
                lineTo(335f, 335f)
                lineTo(335f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(625f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(395f, 180f)
                lineTo(395f, 335f)
                lineTo(625f, 335f)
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
                moveTo(625f, 335f)
                lineTo(625f, 395f)
                lineTo(625f, 335f)
                close()
                moveTo(335f, 395f)
                close()
                moveTo(565f, 395f)
                close()
                moveTo(625f, 335f)
                close()
            }
        }.build()
        return _ResponsiveLayout!!
    }

@Suppress("ObjectPropertyName")
private var _ResponsiveLayout: ImageVector? = null
