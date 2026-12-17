package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableRestaurant: ImageVector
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
                moveTo(692f, 440f)
                lineTo(269f, 440f)
                lineTo(255f, 540f)
                lineTo(705f, 540f)
                lineTo(692f, 440f)
                close()
                moveTo(160f, 800f)
                lineTo(209f, 440f)
                lineTo(67f, 440f)
                lineTo(147f, 160f)
                lineTo(813f, 160f)
                lineTo(893f, 440f)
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
