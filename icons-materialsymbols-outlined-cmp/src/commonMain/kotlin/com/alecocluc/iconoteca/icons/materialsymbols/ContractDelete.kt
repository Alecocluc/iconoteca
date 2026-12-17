package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ContractDelete: ImageVector
    get() {
        if (_ContractDelete != null) {
            return _ContractDelete!!
        }
        _ContractDelete = ImageVector.Builder(
            name = "ContractDelete",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(762f, 769f)
                lineTo(677f, 854f)
                lineTo(635f, 812f)
                lineTo(720f, 727f)
                lineTo(635f, 642f)
                lineTo(677f, 600f)
                lineTo(762f, 685f)
                lineTo(847f, 600f)
                lineTo(889f, 642f)
                lineTo(804f, 727f)
                lineTo(889f, 812f)
                lineTo(847f, 854f)
                lineTo(762f, 769f)
                close()
                moveTo(225f, 880f)
                quadTo(181f, 880f, 150.5f, 849.5f)
                quadTo(120f, 819f, 120f, 775f)
                lineTo(120f, 640f)
                lineTo(240f, 640f)
                lineTo(240f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 526f)
                quadTo(826f, 521f, 811f, 518f)
                quadTo(796f, 515f, 780f, 513f)
                lineTo(780f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 640f)
                lineTo(566f, 640f)
                quadTo(560f, 654f, 556f, 669f)
                quadTo(552f, 684f, 550f, 700f)
                lineTo(180f, 700f)
                lineTo(180f, 775f)
                quadTo(180f, 794f, 193f, 807f)
                quadTo(206f, 820f, 224f, 820f)
                lineTo(569f, 820f)
                quadTo(577f, 837f, 588f, 852f)
                quadTo(599f, 867f, 612f, 880f)
                lineTo(225f, 880f)
                close()
                moveTo(360f, 320f)
                lineTo(360f, 260f)
                lineTo(720f, 260f)
                lineTo(720f, 320f)
                lineTo(360f, 320f)
                close()
                moveTo(360f, 440f)
                lineTo(360f, 380f)
                lineTo(720f, 380f)
                lineTo(720f, 440f)
                lineTo(360f, 440f)
                close()
                moveTo(569f, 820f)
                lineTo(180f, 820f)
                lineTo(550f, 820f)
                lineTo(548f, 820f)
                lineTo(569f, 820f)
                close()
            }
        }.build()
        return _ContractDelete!!
    }

@Suppress("ObjectPropertyName")
private var _ContractDelete: ImageVector? = null
