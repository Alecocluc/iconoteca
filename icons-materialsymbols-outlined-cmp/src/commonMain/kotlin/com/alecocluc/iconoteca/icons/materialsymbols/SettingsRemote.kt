package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SettingsRemote: ImageVector
    get() {
        if (_SettingsRemote != null) {
            return _SettingsRemote!!
        }
        _SettingsRemote = ImageVector.Builder(
            name = "SettingsRemote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 920f)
                quadTo(342f, 920f, 331f, 909f)
                quadTo(320f, 898f, 320f, 882f)
                lineTo(320f, 398f)
                quadTo(320f, 382f, 331f, 371f)
                quadTo(342f, 360f, 358f, 360f)
                lineTo(602f, 360f)
                quadTo(618f, 360f, 629f, 371f)
                quadTo(640f, 382f, 640f, 398f)
                lineTo(640f, 882f)
                quadTo(640f, 898f, 629f, 909f)
                quadTo(618f, 920f, 602f, 920f)
                lineTo(358f, 920f)
                close()
                moveTo(480f, 562f)
                quadTo(497f, 562f, 509.5f, 549.5f)
                quadTo(522f, 537f, 522f, 520f)
                quadTo(522f, 502f, 510f, 489f)
                quadTo(498f, 476f, 480f, 476f)
                quadTo(462f, 476f, 449f, 489f)
                quadTo(436f, 502f, 436f, 520f)
                quadTo(436f, 538f, 449f, 550f)
                quadTo(462f, 562f, 480f, 562f)
                close()
                moveTo(324f, 284f)
                lineTo(282f, 242f)
                quadTo(322f, 202f, 373f, 181f)
                quadTo(424f, 160f, 480f, 160f)
                quadTo(536f, 160f, 587f, 181f)
                quadTo(638f, 202f, 678f, 242f)
                lineTo(636f, 284f)
                quadTo(604f, 253f, 564f, 236.5f)
                quadTo(524f, 220f, 480f, 220f)
                quadTo(436f, 220f, 396f, 236.5f)
                quadTo(356f, 253f, 324f, 284f)
                close()
                moveTo(210f, 171f)
                lineTo(168f, 128f)
                quadTo(231f, 67f, 311.5f, 33.5f)
                quadTo(392f, 0f, 480f, 0f)
                quadTo(568f, 0f, 648.5f, 33.5f)
                quadTo(729f, 67f, 790f, 130f)
                lineTo(747f, 172f)
                quadTo(694f, 118f, 624.5f, 89f)
                quadTo(555f, 60f, 480f, 60f)
                quadTo(404f, 60f, 334f, 88.5f)
                quadTo(264f, 117f, 210f, 171f)
                close()
                moveTo(380f, 860f)
                lineTo(580f, 860f)
                lineTo(580f, 420f)
                lineTo(380f, 420f)
                lineTo(380f, 860f)
                close()
                moveTo(380f, 860f)
                lineTo(580f, 860f)
                lineTo(380f, 860f)
                close()
            }
        }.build()
        return _SettingsRemote!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsRemote: ImageVector? = null
