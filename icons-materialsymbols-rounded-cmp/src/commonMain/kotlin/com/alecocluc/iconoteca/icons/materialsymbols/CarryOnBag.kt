package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CarryOnBag: ImageVector
    get() {
        if (_CarryOnBag != null) {
            return _CarryOnBag!!
        }
        _CarryOnBag = ImageVector.Builder(
            name = "CarryOnBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(633f, 680f)
                quadTo(683f, 680f, 718f, 715f)
                quadTo(753f, 750f, 753f, 800f)
                quadTo(753f, 850f, 718f, 885f)
                quadTo(683f, 920f, 633f, 920f)
                quadTo(589f, 920f, 555.5f, 893.5f)
                quadTo(522f, 867f, 516f, 825f)
                lineTo(292f, 825f)
                quadTo(267.25f, 825f, 249.63f, 807.37f)
                quadTo(232f, 789.75f, 232f, 765f)
                lineTo(232f, 356f)
                quadTo(232f, 331.25f, 249.63f, 313.62f)
                quadTo(267.25f, 296f, 292f, 296f)
                lineTo(573f, 296f)
                lineTo(573f, 140f)
                lineTo(519f, 140f)
                quadTo(506.25f, 140f, 497.63f, 131.32f)
                quadTo(489f, 122.65f, 489f, 109.82f)
                quadTo(489f, 97f, 497.63f, 88.5f)
                quadTo(506.25f, 80f, 519f, 80f)
                lineTo(603f, 80f)
                quadTo(615.75f, 80f, 624.38f, 88.62f)
                quadTo(633f, 97.25f, 633f, 110f)
                lineTo(633f, 680f)
                close()
                moveTo(358f, 765f)
                lineTo(358f, 356f)
                lineTo(292f, 356f)
                lineTo(292f, 765f)
                lineTo(358f, 765f)
                close()
                moveTo(418f, 356f)
                lineTo(418f, 765f)
                lineTo(517f, 765f)
                quadTo(523.55f, 742.87f, 538.27f, 724.44f)
                quadTo(553f, 706f, 573f, 695f)
                lineTo(573f, 356f)
                lineTo(418f, 356f)
                close()
                moveTo(682.5f, 849.62f)
                quadTo(703f, 829.24f, 703f, 800.12f)
                quadTo(703f, 771f, 682.62f, 750.5f)
                quadTo(662.24f, 730f, 633.12f, 730f)
                quadTo(604f, 730f, 583.5f, 750.38f)
                quadTo(563f, 770.76f, 563f, 799.88f)
                quadTo(563f, 829f, 583.38f, 849.5f)
                quadTo(603.76f, 870f, 632.88f, 870f)
                quadTo(662f, 870f, 682.5f, 849.62f)
                close()
                moveTo(633f, 795f)
                close()
                moveTo(418f, 560f)
                close()
                moveTo(358f, 765f)
                lineTo(358f, 356f)
                lineTo(358f, 765f)
                close()
                moveTo(418f, 356f)
                lineTo(418f, 765f)
                lineTo(418f, 356f)
                close()
            }
        }.build()
        return _CarryOnBag!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBag: ImageVector? = null
