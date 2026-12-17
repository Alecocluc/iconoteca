package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GarageDoor: ImageVector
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
                moveTo(220f, 802f)
                quadTo(195.25f, 802f, 177.63f, 784.37f)
                quadTo(160f, 766.75f, 160f, 742f)
                lineTo(160f, 388f)
                lineTo(105f, 388f)
                quadTo(94.5f, 388f, 90.75f, 378f)
                quadTo(87f, 368f, 96f, 361f)
                lineTo(445f, 108f)
                quadTo(460.53f, 97f, 479.77f, 97f)
                quadTo(499f, 97f, 515f, 108f)
                lineTo(863f, 361f)
                quadTo(872f, 368f, 868.25f, 378f)
                quadTo(864.5f, 388f, 854f, 388f)
                lineTo(800f, 388f)
                lineTo(800f, 742f)
                quadTo(800f, 766.75f, 782.38f, 784.37f)
                quadTo(764.75f, 802f, 740f, 802f)
                lineTo(220f, 802f)
                close()
                moveTo(220f, 344.82f)
                lineTo(220f, 742f)
                lineTo(305f, 742f)
                lineTo(305f, 399f)
                quadTo(305f, 386.25f, 313.63f, 377.62f)
                quadTo(322.25f, 369f, 335f, 369f)
                lineTo(625f, 369f)
                quadTo(637.75f, 369f, 646.38f, 377.62f)
                quadTo(655f, 386.25f, 655f, 399f)
                lineTo(655f, 742f)
                lineTo(740f, 742f)
                lineTo(740f, 346f)
                lineTo(480f, 156f)
                lineTo(220f, 344.82f)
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
