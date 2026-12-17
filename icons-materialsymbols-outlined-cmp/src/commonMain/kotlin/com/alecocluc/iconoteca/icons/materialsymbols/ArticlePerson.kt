package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArticlePerson: ImageVector
    get() {
        if (_ArticlePerson != null) {
            return _ArticlePerson!!
        }
        _ArticlePerson = ImageVector.Builder(
            name = "ArticlePerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 404f)
                lineTo(180f, 371f)
                lineTo(180f, 780f)
                close()
                moveTo(277f, 510f)
                lineTo(530.7f, 510f)
                quadTo(533f, 494f, 537f, 479f)
                quadTo(541f, 464f, 549f, 450f)
                lineTo(277f, 450f)
                lineTo(277f, 510f)
                close()
                moveTo(277f, 681f)
                lineTo(475f, 681f)
                quadTo(492f, 667f, 511.5f, 657.5f)
                quadTo(531f, 648f, 552f, 641f)
                lineTo(552f, 621f)
                lineTo(277f, 621f)
                lineTo(277f, 681f)
                close()
                moveTo(277f, 339f)
                lineTo(683f, 339f)
                lineTo(683f, 279f)
                lineTo(277f, 279f)
                lineTo(277f, 339f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 525f)
                quadTo(840f, 488f, 823.5f, 456.5f)
                quadTo(807f, 425f, 780f, 404f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(428f, 780f)
                lineTo(428f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(617.5f, 591.5f)
                quadTo(590f, 564f, 590f, 525f)
                quadTo(590f, 486f, 617.5f, 458.5f)
                quadTo(645f, 431f, 684f, 431f)
                quadTo(723f, 431f, 750.5f, 458.5f)
                quadTo(778f, 486f, 778f, 525f)
                quadTo(778f, 564f, 750.5f, 591.5f)
                quadTo(723f, 619f, 684f, 619f)
                quadTo(645f, 619f, 617.5f, 591.5f)
                close()
                moveTo(488f, 840f)
                lineTo(488f, 789f)
                quadTo(488f, 763f, 499f, 744.5f)
                quadTo(510f, 726f, 530f, 716f)
                quadTo(567f, 697f, 605f, 688f)
                quadTo(643f, 679f, 684f, 679f)
                quadTo(725f, 679f, 763f, 687.5f)
                quadTo(801f, 696f, 838f, 716f)
                quadTo(858f, 725f, 869f, 744f)
                quadTo(880f, 763f, 880f, 789f)
                lineTo(880f, 840f)
                lineTo(488f, 840f)
                close()
            }
        }.build()
        return _ArticlePerson!!
    }

@Suppress("ObjectPropertyName")
private var _ArticlePerson: ImageVector? = null
