package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CircleNotifications: ImageVector
    get() {
        if (_CircleNotifications != null) {
            return _CircleNotifications!!
        }
        _CircleNotifications = ImageVector.Builder(
            name = "CircleNotifications",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(519.5f, 727f)
                quadTo(536f, 710f, 536f, 687f)
                lineTo(423f, 687f)
                quadTo(423f, 710f, 440f, 727f)
                quadTo(457f, 744f, 480f, 744f)
                quadTo(503f, 744f, 519.5f, 727f)
                close()
                moveTo(286f, 627f)
                lineTo(673f, 627f)
                lineTo(673f, 567f)
                lineTo(633f, 567f)
                lineTo(633f, 452f)
                quadTo(633f, 392f, 601.5f, 341.5f)
                quadTo(570f, 291f, 513f, 280f)
                lineTo(513f, 250f)
                quadTo(513f, 236f, 503.5f, 226.5f)
                quadTo(494f, 217f, 480f, 217f)
                quadTo(466f, 217f, 456f, 226.5f)
                quadTo(446f, 236f, 446f, 250f)
                lineTo(446f, 280f)
                quadTo(389f, 291f, 357.5f, 339f)
                quadTo(326f, 387f, 326f, 446f)
                lineTo(326f, 567f)
                lineTo(286f, 567f)
                lineTo(286f, 627f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _CircleNotifications!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotifications: ImageVector? = null
