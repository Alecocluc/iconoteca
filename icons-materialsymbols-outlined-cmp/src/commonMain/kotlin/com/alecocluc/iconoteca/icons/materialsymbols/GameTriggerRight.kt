package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameTriggerRight: ImageVector
    get() {
        if (_GameTriggerRight != null) {
            return _GameTriggerRight!!
        }
        _GameTriggerRight = ImageVector.Builder(
            name = "GameTriggerRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 314f)
                quadTo(80f, 250f, 124.5f, 205f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205f)
                quadTo(880f, 250f, 880f, 314f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275f, 793f, 247.5f)
                quadTo(766f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194f, 220f, 167f, 247.5f)
                quadTo(140f, 275f, 140f, 314f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
                moveTo(263f, 622f)
                lineTo(313f, 622f)
                lineTo(313f, 513f)
                lineTo(356f, 513f)
                lineTo(420f, 622f)
                lineTo(478f, 622f)
                lineTo(401f, 498f)
                quadTo(427f, 487f, 440f, 469f)
                quadTo(453f, 451f, 453f, 425f)
                quadTo(453f, 384f, 427f, 362.5f)
                quadTo(401f, 341f, 350f, 341f)
                lineTo(263f, 341f)
                lineTo(263f, 622f)
                close()
                moveTo(313f, 469f)
                lineTo(313f, 386f)
                lineTo(348f, 386f)
                quadTo(374f, 386f, 388f, 397f)
                quadTo(402f, 408f, 402f, 428f)
                quadTo(402f, 448f, 387f, 458.5f)
                quadTo(372f, 469f, 343f, 469f)
                lineTo(313f, 469f)
                close()
                moveTo(567f, 622f)
                lineTo(617f, 622f)
                lineTo(617f, 387f)
                lineTo(701f, 387f)
                lineTo(701f, 341f)
                lineTo(482f, 341f)
                lineTo(482f, 387f)
                lineTo(567f, 387f)
                lineTo(567f, 622f)
                close()
            }
        }.build()
        return _GameTriggerRight!!
    }

@Suppress("ObjectPropertyName")
private var _GameTriggerRight: ImageVector? = null
