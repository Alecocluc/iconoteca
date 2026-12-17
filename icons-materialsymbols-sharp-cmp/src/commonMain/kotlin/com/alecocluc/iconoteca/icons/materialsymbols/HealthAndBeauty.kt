package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HealthAndBeauty: ImageVector
    get() {
        if (_HealthAndBeauty != null) {
            return _HealthAndBeauty!!
        }
        _HealthAndBeauty = ImageVector.Builder(
            name = "HealthAndBeauty",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197f, 880f)
                lineTo(40f, 448f)
                lineTo(246f, 327f)
                lineTo(246f, 81f)
                lineTo(370f, 81f)
                lineTo(370f, 327f)
                lineTo(576f, 448f)
                lineTo(419f, 880f)
                lineTo(197f, 880f)
                close()
                moveTo(651f, 880f)
                lineTo(651f, 820f)
                lineTo(826f, 820f)
                lineTo(826f, 716f)
                lineTo(651f, 716f)
                lineTo(651f, 656f)
                lineTo(826f, 656f)
                lineTo(826f, 552f)
                lineTo(651f, 552f)
                lineTo(651f, 492f)
                lineTo(826f, 492f)
                lineTo(826f, 388f)
                lineTo(651f, 388f)
                lineTo(651f, 328f)
                lineTo(826f, 328f)
                lineTo(826f, 224f)
                lineTo(651f, 224f)
                lineTo(651f, 164f)
                lineTo(920f, 164f)
                lineTo(920f, 880f)
                lineTo(651f, 880f)
                close()
                moveTo(240.2f, 820f)
                lineTo(376f, 820f)
                lineTo(501f, 475f)
                lineTo(354f, 389f)
                lineTo(262f, 389f)
                lineTo(115f, 475f)
                lineTo(240.2f, 820f)
                close()
                moveTo(308f, 604f)
                close()
            }
        }.build()
        return _HealthAndBeauty!!
    }

@Suppress("ObjectPropertyName")
private var _HealthAndBeauty: ImageVector? = null
