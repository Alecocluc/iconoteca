package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TableRestaurant: ImageVector
    get() {
        if (_TableRestaurant != null) {
            return _TableRestaurant!!
        }
        _TableRestaurant = ImageVector.Builder(
            name = "TableRestaurant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(146f, 380f)
                lineTo(813f, 380f)
                lineTo(768f, 220f)
                lineTo(193f, 220f)
                lineTo(146f, 380f)
                close()
                moveTo(480f, 300f)
                close()
                moveTo(692f, 440f)
                lineTo(269f, 440f)
                lineTo(255f, 540f)
                lineTo(705f, 540f)
                lineTo(692f, 440f)
                close()
                moveTo(160f, 800f)
                lineTo(209f, 440f)
                lineTo(120f, 440f)
                quadTo(100f, 440f, 88.5f, 424f)
                quadTo(77f, 408f, 82f, 389f)
                lineTo(139f, 189f)
                quadTo(143f, 176f, 153f, 168f)
                quadTo(163f, 160f, 177f, 160f)
                lineTo(783f, 160f)
                quadTo(797f, 160f, 807f, 168f)
                quadTo(817f, 176f, 821f, 189f)
                lineTo(878f, 389f)
                quadTo(883f, 408f, 871.5f, 424f)
                quadTo(860f, 440f, 840f, 440f)
                lineTo(752f, 440f)
                lineTo(800f, 800f)
                lineTo(740f, 800f)
                lineTo(713f, 600f)
                lineTo(247f, 600f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
            }
        }.build()
        return _TableRestaurant!!
    }

@Suppress("ObjectPropertyName")
private var _TableRestaurant: ImageVector? = null
