package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Rockrms: ImageVector
    get() {
        if (_Rockrms != null) {
            return _Rockrms!!
        }
        _Rockrms = ImageVector.Builder(
            name = "Rockrms",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(413.4f, 427.5f)
                lineToRelative(-90f, 0f)
                lineToRelative(-112f, -131.3f)
                curveToRelative(-17.9f, -20.4f, -3.9f, -56.1f, 26.6f, -56.1f)
                lineToRelative(75.3f, 0f)
                lineToRelative(-84.6f, -99.3f)
                lineToRelative(-84.3f, 98.9f)
                lineToRelative(-90f, 0f)
                lineToRelative(147.1f, -172.5f)
                curveToRelative(14.4f, -18.4f, 41.3f, -17.3f, 54.5f, 0f)
                lineTo(413.7f, 252.3f)
                curveToRelative(19f, 22.8f, 2f, 57.2f, -27.6f, 56.1f)
                curveToRelative(-0.6f, 0f, -74.2f, 0.2f, -74.2f, 0.2f)
                lineTo(413.4f, 427.5f)
                close()
            }
        }.build()
        return _Rockrms!!
    }

@Suppress("ObjectPropertyName")
private var _Rockrms: ImageVector? = null
