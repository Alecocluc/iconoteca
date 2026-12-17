package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FoodBank: ImageVector
    get() {
        if (_FoodBank != null) {
            return _FoodBank!!
        }
        _FoodBank = ImageVector.Builder(
            name = "FoodBank",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 720f)
                lineTo(440f, 720f)
                lineTo(440f, 560f)
                quadTo(465f, 560f, 482.5f, 542.5f)
                quadTo(500f, 525f, 500f, 500f)
                lineTo(500f, 380f)
                lineTo(460f, 380f)
                lineTo(460f, 500f)
                lineTo(440f, 500f)
                lineTo(440f, 380f)
                lineTo(400f, 380f)
                lineTo(400f, 500f)
                lineTo(380f, 500f)
                lineTo(380f, 380f)
                lineTo(340f, 380f)
                lineTo(340f, 500f)
                quadTo(340f, 525f, 357.5f, 542.5f)
                quadTo(375f, 560f, 400f, 560f)
                lineTo(400f, 720f)
                close()
                moveTo(560f, 720f)
                lineTo(600f, 720f)
                lineTo(600f, 380f)
                quadTo(567f, 380f, 543.5f, 403.5f)
                quadTo(520f, 427f, 520f, 460f)
                lineTo(520f, 580f)
                lineTo(560f, 580f)
                lineTo(560f, 720f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _FoodBank!!
    }

@Suppress("ObjectPropertyName")
private var _FoodBank: ImageVector? = null
