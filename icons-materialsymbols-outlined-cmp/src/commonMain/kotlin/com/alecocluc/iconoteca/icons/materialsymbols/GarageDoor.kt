package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GarageDoor: ImageVector
    get() {
        if (_GarageDoor != null) {
            return _GarageDoor!!
        }
        _GarageDoor = ImageVector.Builder(
            name = "GarageDoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(305f, 742f)
                lineTo(305f, 369f)
                lineTo(655f, 369f)
                lineTo(655f, 742f)
                lineTo(655f, 369f)
                lineTo(305f, 369f)
                lineTo(305f, 742f)
                close()
                moveTo(160f, 802f)
                lineTo(160f, 388f)
                lineTo(59f, 388f)
                lineTo(480f, 82f)
                lineTo(900f, 388f)
                lineTo(800f, 388f)
                lineTo(800f, 802f)
                lineTo(160f, 802f)
                close()
                moveTo(220f, 742f)
                lineTo(305f, 742f)
                lineTo(305f, 369f)
                lineTo(655f, 369f)
                lineTo(655f, 742f)
                lineTo(740f, 742f)
                lineTo(740f, 346f)
                lineTo(480f, 156f)
                lineTo(220f, 344.82f)
                lineTo(220f, 742f)
                close()
                moveTo(344f, 742f)
                lineTo(615f, 742f)
                lineTo(615f, 657f)
                lineTo(344f, 657f)
                lineTo(344f, 742f)
                close()
                moveTo(344f, 618f)
                lineTo(615f, 618f)
                lineTo(615f, 533f)
                lineTo(344f, 533f)
                lineTo(344f, 618f)
                close()
                moveTo(344f, 494f)
                lineTo(615f, 494f)
                lineTo(615f, 409f)
                lineTo(344f, 409f)
                lineTo(344f, 494f)
                close()
                moveTo(480f, 305f)
                quadTo(492f, 305f, 501f, 296f)
                quadTo(510f, 287f, 510f, 274.5f)
                quadTo(510f, 262f, 501f, 253.5f)
                quadTo(492f, 245f, 479.5f, 245f)
                quadTo(467f, 245f, 458.5f, 253.62f)
                quadTo(450f, 262.25f, 450f, 275f)
                quadTo(450f, 287f, 458.63f, 296f)
                quadTo(467.25f, 305f, 480f, 305f)
                close()
            }
        }.build()
        return _GarageDoor!!
    }

@Suppress("ObjectPropertyName")
private var _GarageDoor: ImageVector? = null
