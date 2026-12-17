package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NextPlan: ImageVector
    get() {
        if (_NextPlan != null) {
            return _NextPlan!!
        }
        _NextPlan = ImageVector.Builder(
            name = "NextPlan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 554f)
                lineTo(300f, 554f)
                quadTo(305f, 490f, 351.5f, 447f)
                quadTo(398f, 404f, 463f, 404f)
                quadTo(505f, 404f, 549f, 428f)
                quadTo(593f, 452f, 621f, 494f)
                lineTo(533f, 494f)
                lineTo(533f, 554f)
                lineTo(720f, 554f)
                lineTo(720f, 367f)
                lineTo(660f, 367f)
                lineTo(660f, 453f)
                quadTo(623f, 399f, 569f, 371.5f)
                quadTo(515f, 344f, 463f, 344f)
                quadTo(372f, 344f, 308.5f, 405f)
                quadTo(245f, 466f, 240f, 554f)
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
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _NextPlan!!
    }

@Suppress("ObjectPropertyName")
private var _NextPlan: ImageVector? = null
