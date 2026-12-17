package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlashlightOff: ImageVector
    get() {
        if (_FlashlightOff != null) {
            return _FlashlightOff!!
        }
        _FlashlightOff = ImageVector.Builder(
            name = "FlashlightOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(806f, 873f)
                lineTo(630f, 697f)
                lineTo(630f, 880f)
                lineTo(330f, 880f)
                lineTo(330f, 397f)
                lineTo(56f, 123f)
                lineTo(99f, 80f)
                lineTo(848f, 830f)
                lineTo(806f, 873f)
                close()
                moveTo(390f, 820f)
                lineTo(570f, 820f)
                lineTo(570f, 637f)
                lineTo(390f, 457f)
                lineTo(390f, 820f)
                close()
                moveTo(630f, 527f)
                lineTo(570f, 466f)
                lineTo(570f, 422f)
                lineTo(660f, 291f)
                lineTo(660f, 256f)
                lineTo(360f, 256f)
                lineTo(300f, 196f)
                lineTo(660f, 196f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 196f)
                lineTo(240f, 136f)
                lineTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 305f)
                lineTo(630f, 437f)
                lineTo(630f, 527f)
                close()
                moveTo(480f, 547f)
                close()
                moveTo(510f, 407f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null
