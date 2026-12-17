package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SyncArrowDown: ImageVector
    get() {
        if (_SyncArrowDown != null) {
            return _SyncArrowDown!!
        }
        _SyncArrowDown = ImageVector.Builder(
            name = "SyncArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98f, 779f)
                lineTo(98f, 719f)
                lineTo(173f, 719f)
                quadTo(112f, 677f, 77.5f, 612.5f)
                quadTo(43f, 548f, 43f, 474f)
                quadTo(43f, 368f, 109f, 287.5f)
                quadTo(175f, 207f, 278f, 186f)
                lineTo(278f, 248f)
                quadTo(200f, 268f, 151.5f, 330.5f)
                quadTo(103f, 393f, 103f, 474f)
                quadTo(103f, 537f, 133.5f, 591.5f)
                quadTo(164f, 646f, 218f, 677f)
                lineTo(218f, 599f)
                lineTo(278f, 599f)
                lineTo(278f, 779f)
                lineTo(98f, 779f)
                close()
                moveTo(398f, 764f)
                lineTo(398f, 702f)
                quadTo(476f, 682f, 524.5f, 618.5f)
                quadTo(573f, 555f, 573f, 474f)
                quadTo(573f, 411f, 542f, 358f)
                quadTo(511f, 305f, 458f, 273f)
                lineTo(458f, 356f)
                lineTo(398f, 356f)
                lineTo(398f, 176f)
                lineTo(578f, 176f)
                lineTo(578f, 236f)
                lineTo(511f, 236f)
                quadTo(568f, 279f, 600.5f, 341f)
                quadTo(633f, 403f, 633f, 474f)
                quadTo(633f, 580f, 567f, 662f)
                quadTo(501f, 744f, 398f, 764f)
                close()
                moveTo(792f, 800f)
                lineTo(663f, 671f)
                lineTo(705f, 629f)
                lineTo(761f, 685f)
                lineTo(761f, 160f)
                lineTo(821f, 160f)
                lineTo(821f, 686f)
                lineTo(878f, 629f)
                lineTo(920f, 671f)
                lineTo(792f, 800f)
                close()
            }
        }.build()
        return _SyncArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _SyncArrowDown: ImageVector? = null
