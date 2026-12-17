package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Visibility: ImageVector
    get() {
        if (_Visibility != null) {
            return _Visibility!!
        }
        _Visibility = ImageVector.Builder(
            name = "Visibility",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600.5f, 580.5f)
                quadTo(650f, 531f, 650f, 460f)
                quadTo(650f, 389f, 600.5f, 339.5f)
                quadTo(551f, 290f, 480f, 290f)
                quadTo(409f, 290f, 359.5f, 339.5f)
                quadTo(310f, 389f, 310f, 460f)
                quadTo(310f, 531f, 359.5f, 580.5f)
                quadTo(409f, 630f, 480f, 630f)
                quadTo(551f, 630f, 600.5f, 580.5f)
                close()
                moveTo(400.5f, 539.5f)
                quadTo(368f, 507f, 368f, 460f)
                quadTo(368f, 413f, 400.5f, 380.5f)
                quadTo(433f, 348f, 480f, 348f)
                quadTo(527f, 348f, 559.5f, 380.5f)
                quadTo(592f, 413f, 592f, 460f)
                quadTo(592f, 507f, 559.5f, 539.5f)
                quadTo(527f, 572f, 480f, 572f)
                quadTo(433f, 572f, 400.5f, 539.5f)
                close()
                moveTo(216f, 677f)
                quadTo(98f, 594f, 40f, 460f)
                quadTo(98f, 326f, 216f, 243f)
                quadTo(334f, 160f, 480f, 160f)
                quadTo(626f, 160f, 744f, 243f)
                quadTo(862f, 326f, 920f, 460f)
                quadTo(862f, 594f, 744f, 677f)
                quadTo(626f, 760f, 480f, 760f)
                quadTo(334f, 760f, 216f, 677f)
                close()
                moveTo(480f, 460f)
                close()
                moveTo(702.5f, 634.5f)
                quadTo(804f, 569f, 857f, 460f)
                quadTo(804f, 351f, 702.5f, 285.5f)
                quadTo(601f, 220f, 480f, 220f)
                quadTo(359f, 220f, 257.5f, 285.5f)
                quadTo(156f, 351f, 102f, 460f)
                quadTo(156f, 569f, 257.5f, 634.5f)
                quadTo(359f, 700f, 480f, 700f)
                quadTo(601f, 700f, 702.5f, 634.5f)
                close()
            }
        }.build()
        return _Visibility!!
    }

@Suppress("ObjectPropertyName")
private var _Visibility: ImageVector? = null
