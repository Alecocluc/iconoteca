package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Dochub: ImageVector
    get() {
        if (_Dochub != null) {
            return _Dochub!!
        }
        _Dochub = ImageVector.Builder(
            name = "Dochub",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(413.9f, 160f)
                lineTo(272f, 160f)
                lineTo(272f, 19.6f)
                lineTo(413.9f, 160f)
                close()
                moveTo(320f, 192f)
                lineToRelative(0f, 130f)
                curveToRelative(0f, 66.8f, -36.5f, 100.1f, -113.3f, 100.1f)
                lineToRelative(-94.7f, 0f)
                lineToRelative(0f, -337.3f)
                lineToRelative(94.7f, 0f)
                curveToRelative(12f, 0f, 23.1f, 0.8f, 33.1f, 2.5f)
                lineToRelative(0f, -84f)
                curveTo(228.9f, 1.1f, 217.4f, 0f, 205.2f, 0f)
                lineTo(16f, 0f)
                lineTo(16f, 512f)
                lineTo(205.2f, 512f)
                curveTo(345.7f, 512f, 416f, 447.4f, 416f, 318.1f)
                lineToRelative(0f, -126.1f)
                lineToRelative(-96f, 0f)
                close()
            }
        }.build()
        return _Dochub!!
    }

@Suppress("ObjectPropertyName")
private var _Dochub: ImageVector? = null
