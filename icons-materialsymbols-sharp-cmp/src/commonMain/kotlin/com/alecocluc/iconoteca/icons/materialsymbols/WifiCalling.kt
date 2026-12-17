package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WifiCalling: ImageVector
    get() {
        if (_WifiCalling != null) {
            return _WifiCalling!!
        }
        _WifiCalling = ImageVector.Builder(
            name = "WifiCalling",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 336f, 625f)
                quadTo(233f, 523f, 176.5f, 406f)
                quadTo(120f, 289f, 120f, 180f)
                lineTo(120f, 120f)
                lineTo(335f, 120f)
                lineTo(375f, 309f)
                lineTo(258f, 428f)
                quadTo(286f, 473f, 315.5f, 511.5f)
                quadTo(345f, 550f, 377f, 582f)
                quadTo(413f, 618f, 454f, 649.5f)
                quadTo(495f, 681f, 542f, 707f)
                lineTo(659f, 586f)
                lineTo(840f, 625f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(229f, 372f)
                lineTo(310f, 290f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                quadTo(180f, 218f, 191.5f, 265f)
                quadTo(203f, 312f, 229f, 372f)
                close()
                moveTo(598f, 735f)
                quadTo(639f, 754f, 687f, 766f)
                quadTo(735f, 778f, 780f, 780f)
                lineTo(780f, 673f)
                lineTo(677f, 652f)
                lineTo(598f, 735f)
                close()
                moveTo(229f, 372f)
                close()
                moveTo(598f, 735f)
                close()
                moveTo(673f, 404f)
                lineTo(464f, 194f)
                quadTo(510f, 158f, 563.5f, 139f)
                quadTo(617f, 120f, 673f, 120f)
                quadTo(731f, 120f, 784.5f, 139f)
                quadTo(838f, 158f, 883f, 194f)
                lineTo(673f, 404f)
                close()
                moveTo(673f, 319f)
                lineTo(787f, 205f)
                quadTo(761f, 192f, 732.5f, 186f)
                quadTo(704f, 180f, 673f, 180f)
                quadTo(644f, 180f, 615.5f, 186.5f)
                quadTo(587f, 193f, 559f, 205f)
                lineTo(673f, 319f)
                close()
                moveTo(673f, 319f)
                close()
            }
        }.build()
        return _WifiCalling!!
    }

@Suppress("ObjectPropertyName")
private var _WifiCalling: ImageVector? = null
