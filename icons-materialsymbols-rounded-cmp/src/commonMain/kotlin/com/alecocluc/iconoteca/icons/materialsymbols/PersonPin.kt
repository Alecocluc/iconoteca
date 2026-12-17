package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PersonPin: ImageVector
    get() {
        if (_PersonPin != null) {
            return _PersonPin!!
        }
        _PersonPin = ImageVector.Builder(
            name = "PersonPin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(359f, 799f)
                lineTo(180f, 799f)
                quadTo(156f, 799f, 138f, 781f)
                quadTo(120f, 763f, 120f, 739f)
                lineTo(120f, 139f)
                quadTo(120f, 114f, 138f, 96.5f)
                quadTo(156f, 79f, 180f, 79f)
                lineTo(780f, 79f)
                quadTo(804f, 79f, 822f, 96.5f)
                quadTo(840f, 114f, 840f, 139f)
                lineTo(840f, 739f)
                quadTo(840f, 763f, 822f, 781f)
                quadTo(804f, 799f, 780f, 799f)
                lineTo(601f, 799f)
                lineTo(501f, 899f)
                quadTo(496f, 904f, 491f, 906f)
                quadTo(486f, 908f, 480f, 908f)
                quadTo(474f, 908f, 469f, 906f)
                quadTo(464f, 904f, 459f, 899f)
                lineTo(359f, 799f)
                close()
                moveTo(180f, 702f)
                quadTo(240f, 646f, 316f, 611.5f)
                quadTo(392f, 577f, 480f, 577f)
                quadTo(568f, 577f, 644f, 611.5f)
                quadTo(720f, 646f, 780f, 702f)
                lineTo(780f, 139f)
                lineTo(180f, 139f)
                lineTo(180f, 702f)
                close()
                moveTo(580f, 458f)
                quadTo(620f, 418f, 620f, 360f)
                quadTo(620f, 302f, 580f, 262f)
                quadTo(540f, 222f, 482f, 222f)
                quadTo(424f, 222f, 384f, 262f)
                quadTo(344f, 302f, 344f, 360f)
                quadTo(344f, 418f, 384f, 458f)
                quadTo(424f, 498f, 482f, 498f)
                quadTo(540f, 498f, 580f, 458f)
                close()
                moveTo(235f, 739f)
                lineTo(725f, 739f)
                lineTo(725f, 730f)
                quadTo(671f, 684f, 609f, 660.5f)
                quadTo(547f, 637f, 480f, 637f)
                quadTo(413f, 637f, 351f, 660.5f)
                quadTo(289f, 684f, 235f, 730f)
                lineTo(235f, 739f)
                close()
                moveTo(427f, 415f)
                quadTo(404f, 392f, 404f, 360f)
                quadTo(404f, 328f, 427f, 305f)
                quadTo(450f, 282f, 482f, 282f)
                quadTo(514f, 282f, 537f, 305f)
                quadTo(560f, 328f, 560f, 360f)
                quadTo(560f, 392f, 537f, 415f)
                quadTo(514f, 438f, 482f, 438f)
                quadTo(450f, 438f, 427f, 415f)
                close()
                moveTo(480f, 420f)
                close()
            }
        }.build()
        return _PersonPin!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPin: ImageVector? = null
