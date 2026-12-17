package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DineIn: ImageVector
    get() {
        if (_DineIn != null) {
            return _DineIn!!
        }
        _DineIn = ImageVector.Builder(
            name = "DineIn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 286f)
                lineTo(140f, 286f)
                lineTo(140f, 740f)
                lineTo(428f, 740f)
                lineTo(428f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(271.5f, 222f)
                quadTo(242f, 222f, 221f, 201.2f)
                quadTo(200f, 180.41f, 200f, 151.2f)
                quadTo(200f, 122f, 220.86f, 101f)
                quadTo(241.71f, 80f, 271f, 80f)
                quadTo(301f, 80f, 321.5f, 100.8f)
                quadTo(342f, 121.59f, 342f, 150.8f)
                quadTo(342f, 180f, 321.5f, 201f)
                quadTo(301f, 222f, 271.5f, 222f)
                close()
                moveTo(488f, 880f)
                lineTo(488f, 680f)
                lineTo(271f, 680f)
                quadTo(241.71f, 680f, 220.86f, 658.85f)
                quadTo(200f, 637.7f, 200f, 608f)
                lineTo(200f, 360f)
                quadTo(200f, 329.17f, 221.39f, 307.58f)
                quadTo(242.77f, 286f, 273.07f, 286f)
                quadTo(290f, 286f, 305.03f, 292.93f)
                quadTo(320.07f, 299.87f, 331f, 312f)
                quadTo(378.94f, 364.02f, 433.81f, 407.01f)
                quadTo(488.68f, 450f, 559f, 450f)
                lineTo(637f, 450f)
                quadTo(614f, 435f, 599.5f, 410f)
                quadTo(585f, 385f, 585f, 356f)
                lineTo(811f, 356f)
                quadTo(811f, 385f, 796.5f, 410f)
                quadTo(782f, 435f, 759f, 450f)
                lineTo(881f, 450f)
                lineTo(881f, 510f)
                lineTo(728f, 510f)
                lineTo(728f, 880f)
                lineTo(668f, 880f)
                lineTo(668f, 510f)
                lineTo(559f, 510f)
                quadTo(497f, 510f, 443f, 483f)
                quadTo(389f, 456f, 343f, 418f)
                lineTo(343f, 599f)
                lineTo(477f, 599f)
                quadTo(506.29f, 599f, 527.14f, 619.86f)
                quadTo(548f, 640.71f, 548f, 670f)
                lineTo(548f, 880f)
                lineTo(488f, 880f)
                close()
            }
        }.build()
        return _DineIn!!
    }

@Suppress("ObjectPropertyName")
private var _DineIn: ImageVector? = null
