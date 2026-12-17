package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Carpenter: ImageVector
    get() {
        if (_Carpenter != null) {
            return _Carpenter!!
        }
        _Carpenter = ImageVector.Builder(
            name = "Carpenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(615f, 861f)
                quadTo(607f, 869f, 596f, 873.5f)
                quadTo(585f, 878f, 573f, 878f)
                quadTo(561f, 878f, 549.5f, 873.5f)
                quadTo(538f, 869f, 530f, 861f)
                lineTo(451f, 783f)
                quadTo(443f, 775f, 438.5f, 765f)
                quadTo(434f, 755f, 433f, 744f)
                quadTo(432f, 733f, 435.5f, 723f)
                quadTo(439f, 713f, 446f, 703f)
                lineTo(462f, 682f)
                lineTo(123f, 203f)
                lineTo(266f, 60f)
                lineTo(799f, 592f)
                quadTo(808f, 601f, 812.5f, 612f)
                quadTo(817f, 623f, 817f, 634f)
                quadTo(817f, 645f, 812.5f, 656.5f)
                quadTo(808f, 668f, 799f, 677f)
                lineTo(615f, 861f)
                close()
                moveTo(506f, 640f)
                lineTo(632f, 513f)
                lineTo(266f, 145f)
                lineTo(201f, 210f)
                lineTo(506f, 640f)
                close()
                moveTo(572f, 819f)
                lineTo(757f, 634f)
                lineTo(676f, 554f)
                lineTo(492f, 739f)
                lineTo(572f, 819f)
                close()
                moveTo(506f, 640f)
                lineTo(632f, 513f)
                lineTo(506f, 640f)
                close()
            }
        }.build()
        return _Carpenter!!
    }

@Suppress("ObjectPropertyName")
private var _Carpenter: ImageVector? = null
