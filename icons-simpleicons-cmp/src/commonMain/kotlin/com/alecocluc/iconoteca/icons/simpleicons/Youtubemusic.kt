package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Youtubemusic: ImageVector
    get() {
        if (_Youtubemusic != null) {
            return _Youtubemusic!!
        }
        _Youtubemusic = ImageVector.Builder(
            name = "Youtubemusic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.376f, 0f, 0f, 5.376f, 0f, 12f)
                reflectiveCurveToRelative(5.376f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.376f, 12f, -12f)
                reflectiveCurveTo(18.624f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 19.104f)
                curveToRelative(-3.924f, 0f, -7.104f, -3.18f, -7.104f, -7.104f)
                reflectiveCurveTo(8.076f, 4.896f, 12f, 4.896f)
                reflectiveCurveToRelative(7.104f, 3.18f, 7.104f, 7.104f)
                reflectiveCurveToRelative(-3.18f, 7.104f, -7.104f, 7.104f)
                close()
                moveToRelative(0f, -13.332f)
                curveToRelative(-3.432f, 0f, -6.228f, 2.796f, -6.228f, 6.228f)
                reflectiveCurveTo(8.568f, 18.228f, 12f, 18.228f)
                reflectiveCurveToRelative(6.228f, -2.796f, 6.228f, -6.228f)
                reflectiveCurveTo(15.432f, 5.772f, 12f, 5.772f)
                close()
                moveTo(9.684f, 15.54f)
                verticalLineTo(8.46f)
                lineTo(15.816f, 12f)
                lineToRelative(-6.132f, 3.54f)
                close()
            }
        }.build()
        return _Youtubemusic!!
    }

@Suppress("ObjectPropertyName")
private var _Youtubemusic: ImageVector? = null
