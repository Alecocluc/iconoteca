package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrightnessAlert: ImageVector
    get() {
        if (_BrightnessAlert != null) {
            return _BrightnessAlert!!
        }
        _BrightnessAlert = ImageVector.Builder(
            name = "BrightnessAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(503.5f, 670.52f)
                quadTo(513f, 661.04f, 513f, 647.02f)
                quadTo(513f, 633f, 503.52f, 623.5f)
                quadTo(494.04f, 614f, 480.02f, 614f)
                quadTo(466f, 614f, 456.5f, 623.48f)
                quadTo(447f, 632.96f, 447f, 646.98f)
                quadTo(447f, 661f, 456.48f, 670.5f)
                quadTo(465.96f, 680f, 479.98f, 680f)
                quadTo(494f, 680f, 503.5f, 670.52f)
                close()
                moveTo(453f, 527f)
                lineTo(513f, 527f)
                lineTo(513f, 274f)
                lineTo(453f, 274f)
                lineTo(453f, 527f)
                close()
                moveTo(481f, 931f)
                lineTo(346f, 800f)
                lineTo(160f, 800f)
                lineTo(160f, 614f)
                lineTo(26f, 480f)
                lineTo(160f, 346f)
                lineTo(160f, 160f)
                lineTo(346f, 160f)
                lineTo(481f, 26f)
                lineTo(614f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 346f)
                lineTo(934f, 480f)
                lineTo(800f, 614f)
                lineTo(800f, 800f)
                lineTo(614f, 800f)
                lineTo(481f, 931f)
                close()
                moveTo(481f, 847f)
                lineTo(588.92f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 589f)
                lineTo(849f, 480f)
                lineTo(740f, 371f)
                lineTo(740f, 220f)
                lineTo(589f, 220f)
                lineTo(481f, 111f)
                lineTo(371f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 371f)
                lineTo(111f, 480f)
                lineTo(220f, 589f)
                lineTo(220f, 740f)
                lineTo(370f, 740f)
                lineTo(481f, 847f)
                close()
                moveTo(481f, 479f)
                close()
            }
        }.build()
        return _BrightnessAlert!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessAlert: ImageVector? = null
