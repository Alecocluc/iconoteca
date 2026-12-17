package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(303f, 880f)
                lineTo(303f, 731f)
                lineTo(0f, 731f)
                lineTo(189f, 457f)
                lineTo(94f, 457f)
                lineTo(360f, 80f)
                lineTo(480f, 250f)
                lineTo(600f, 80f)
                lineTo(866f, 457f)
                lineTo(772f, 457f)
                lineTo(960f, 731f)
                lineTo(658f, 731f)
                lineTo(658f, 880f)
                lineTo(543f, 880f)
                lineTo(543f, 731f)
                lineTo(418f, 731f)
                lineTo(418f, 880f)
                lineTo(303f, 880f)
                close()
                moveTo(680f, 671f)
                lineTo(845f, 671f)
                lineTo(656f, 397f)
                lineTo(745f, 397f)
                lineTo(600f, 191f)
                lineTo(520f, 306f)
                lineTo(626f, 457f)
                lineTo(532f, 457f)
                lineTo(680f, 671f)
                close()
                moveTo(116f, 671f)
                lineTo(605f, 671f)
                lineTo(416f, 397f)
                lineTo(505f, 397f)
                lineTo(360f, 191f)
                lineTo(215f, 397f)
                lineTo(305f, 397f)
                lineTo(116f, 671f)
                close()
                moveTo(116f, 671f)
                lineTo(305f, 671f)
                lineTo(215f, 671f)
                lineTo(505f, 671f)
                lineTo(416f, 671f)
                lineTo(605f, 671f)
                lineTo(116f, 671f)
                close()
                moveTo(680f, 671f)
                lineTo(532f, 671f)
                lineTo(626f, 671f)
                lineTo(520f, 671f)
                lineTo(745f, 671f)
                lineTo(656f, 671f)
                lineTo(845f, 671f)
                lineTo(680f, 671f)
                close()
                moveTo(543f, 731f)
                lineTo(658f, 731f)
                lineTo(543f, 731f)
                close()
                moveTo(721f, 731f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null
