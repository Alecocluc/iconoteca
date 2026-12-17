package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsBackupRestore: ImageVector
    get() {
        if (_SettingsBackupRestore != null) {
            return _SettingsBackupRestore!!
        }
        _SettingsBackupRestore = ImageVector.Builder(
            name = "SettingsBackupRestore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.96f, 555f)
                quadTo(449f, 555f, 427f, 532.96f)
                quadTo(405f, 510.91f, 405f, 479.96f)
                quadTo(405f, 449f, 427.04f, 427f)
                quadTo(449.09f, 405f, 480.04f, 405f)
                quadTo(511f, 405f, 533f, 427.04f)
                quadTo(555f, 449.09f, 555f, 480.04f)
                quadTo(555f, 511f, 532.96f, 533f)
                quadTo(510.91f, 555f, 479.96f, 555f)
                close()
                moveTo(480f, 840f)
                quadTo(330f, 840f, 225f, 734.5f)
                quadTo(120f, 629f, 120f, 479f)
                lineTo(180f, 479f)
                quadTo(180f, 604f, 267.5f, 692f)
                quadTo(355f, 780f, 480f, 780f)
                quadTo(605.36f, 780f, 692.68f, 692.68f)
                quadTo(780f, 605.36f, 780f, 480f)
                quadTo(780f, 354.64f, 692.68f, 267.32f)
                quadTo(605.36f, 180f, 480f, 180f)
                quadTo(411f, 180f, 351f, 210.5f)
                quadTo(291f, 241f, 246f, 293f)
                lineTo(350f, 293f)
                lineTo(350f, 353f)
                lineTo(142f, 353f)
                lineTo(142f, 145f)
                lineTo(202f, 145f)
                lineTo(202f, 251f)
                quadTo(255f, 189f, 327.22f, 154.5f)
                quadTo(399.43f, 120f, 480f, 120f)
                quadTo(555f, 120f, 620.5f, 148.5f)
                quadTo(686f, 177f, 734.5f, 225.5f)
                quadTo(783f, 274f, 811.5f, 339.5f)
                quadTo(840f, 405f, 840f, 480f)
                quadTo(840f, 555f, 811.5f, 620.5f)
                quadTo(783f, 686f, 734.5f, 734.5f)
                quadTo(686f, 783f, 620.5f, 811.5f)
                quadTo(555f, 840f, 480f, 840f)
                close()
            }
        }.build()
        return _SettingsBackupRestore!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBackupRestore: ImageVector? = null
