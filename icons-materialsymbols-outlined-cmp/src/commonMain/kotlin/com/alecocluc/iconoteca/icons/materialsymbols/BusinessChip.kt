package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BusinessChip: ImageVector
    get() {
        if (_BusinessChip != null) {
            return _BusinessChip!!
        }
        _BusinessChip = ImageVector.Builder(
            name = "BusinessChip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 640f)
                lineTo(600f, 640f)
                quadTo(617f, 640f, 628.5f, 628.5f)
                quadTo(640f, 617f, 640f, 600f)
                lineTo(640f, 440f)
                quadTo(640f, 423f, 628.5f, 411.5f)
                quadTo(617f, 400f, 600f, 400f)
                lineTo(560f, 400f)
                lineTo(560f, 355f)
                quadTo(560f, 341f, 549.5f, 330.5f)
                quadTo(539f, 320f, 525f, 320f)
                lineTo(435f, 320f)
                quadTo(421f, 320f, 410.5f, 330.5f)
                quadTo(400f, 341f, 400f, 355f)
                lineTo(400f, 400f)
                lineTo(360f, 400f)
                quadTo(343f, 400f, 331.5f, 411.5f)
                quadTo(320f, 423f, 320f, 440f)
                lineTo(320f, 600f)
                quadTo(320f, 617f, 331.5f, 628.5f)
                quadTo(343f, 640f, 360f, 640f)
                close()
                moveTo(435f, 400f)
                lineTo(435f, 355f)
                lineTo(525f, 355f)
                lineTo(525f, 400f)
                lineTo(435f, 400f)
                close()
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                lineTo(640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                lineTo(320f, 760f)
                close()
                moveTo(320f, 700f)
                lineTo(640f, 700f)
                quadTo(731f, 700f, 795.5f, 635.5f)
                quadTo(860f, 571f, 860f, 480f)
                quadTo(860f, 389f, 795.5f, 324.5f)
                quadTo(731f, 260f, 640f, 260f)
                lineTo(320f, 260f)
                quadTo(229f, 260f, 164.5f, 324.5f)
                quadTo(100f, 389f, 100f, 480f)
                quadTo(100f, 571f, 164.5f, 635.5f)
                quadTo(229f, 700f, 320f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _BusinessChip!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessChip: ImageVector? = null
