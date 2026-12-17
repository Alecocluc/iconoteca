package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mpv: ImageVector
    get() {
        if (_Mpv != null) {
            return _Mpv!!
        }
        _Mpv = ImageVector.Builder(
            name = "Mpv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(0.312f, 22.775f)
                curveToRelative(-6.153f, 0f, -11.142f, -4.988f, -11.142f, -11.142f)
                reflectiveCurveTo(6.16f, 0.491f, 12.312f, 0.491f)
                curveToRelative(6.154f, 0f, 11.142f, 4.989f, 11.142f, 11.142f)
                reflectiveCurveToRelative(-4.988f, 11.142f, -11.142f, 11.142f)
                close()
                moveToRelative(0.643f, -20.464f)
                arcToRelative(8.587f, 8.587f, 0f, true, false, 0f, 17.174f)
                arcToRelative(8.587f, 8.587f, 0f, false, false, 0f, -17.174f)
                close()
                moveToRelative(-1.113f, 15.257f)
                arcToRelative(5.517f, 5.517f, 0f, true, true, 0f, -11.034f)
                arcToRelative(5.517f, 5.517f, 0f, false, true, 0f, 11.034f)
                close()
                moveToRelative(-1.399f, -7.995f)
                lineTo(14.4f, 11.97f)
                lineToRelative(-3.957f, 2.518f)
                verticalLineTo(9.573f)
                close()
            }
        }.build()
        return _Mpv!!
    }

@Suppress("ObjectPropertyName")
private var _Mpv: ImageVector? = null
