package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 531f)
                lineTo(260f, 810f)
                quadTo(260f, 822.75f, 251.32f, 831.37f)
                quadTo(242.65f, 840f, 229.82f, 840f)
                quadTo(217f, 840f, 208.5f, 831.37f)
                quadTo(200f, 822.75f, 200f, 810f)
                lineTo(200f, 190f)
                quadTo(200f, 177.25f, 208.63f, 168.62f)
                quadTo(217.25f, 160f, 230f, 160f)
                lineTo(519f, 160f)
                quadTo(529.5f, 160f, 537.75f, 166.5f)
                quadTo(546f, 173f, 548f, 184f)
                lineTo(562f, 246f)
                lineTo(770f, 246f)
                quadTo(782.75f, 246f, 791.38f, 254.62f)
                quadTo(800f, 263.25f, 800f, 276f)
                lineTo(800f, 586f)
                quadTo(800f, 598.75f, 791.38f, 607.37f)
                quadTo(782.75f, 616f, 770f, 616f)
                lineTo(568f, 616f)
                quadTo(557.5f, 616f, 549.25f, 610f)
                quadTo(541f, 604f, 539f, 593f)
                lineTo(525f, 531f)
                lineTo(260f, 531f)
                close()
                moveTo(595f, 556f)
                lineTo(740f, 556f)
                lineTo(740f, 306f)
                lineTo(535f, 306f)
                quadTo(524.5f, 306f, 516.25f, 299.5f)
                quadTo(508f, 293f, 506f, 282f)
                lineTo(492f, 220f)
                lineTo(260f, 220f)
                lineTo(260f, 471f)
                lineTo(552f, 471f)
                quadTo(562.5f, 471f, 570.75f, 477f)
                quadTo(579f, 483f, 581f, 494f)
                lineTo(595f, 556f)
                close()
                moveTo(500f, 388f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
