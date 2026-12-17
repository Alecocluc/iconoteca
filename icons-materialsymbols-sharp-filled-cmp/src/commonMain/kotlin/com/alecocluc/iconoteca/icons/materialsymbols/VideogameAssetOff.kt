package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VideogameAssetOff: ImageVector
    get() {
        if (_VideogameAssetOff != null) {
            return _VideogameAssetOff!!
        }
        _VideogameAssetOff = ImageVector.Builder(
            name = "VideogameAssetOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(240f, 240f)
                lineTo(617f, 617f)
                lineTo(531f, 617f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                lineTo(634f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(326f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(806f, 720f)
                lineTo(326f, 240f)
                close()
                moveTo(682.82f, 363f)
                quadTo(664f, 363f, 651f, 376.18f)
                quadTo(638f, 389.35f, 638f, 408.18f)
                quadTo(638f, 427f, 651.18f, 440f)
                quadTo(664.35f, 453f, 683.18f, 453f)
                quadTo(702f, 453f, 715f, 439.82f)
                quadTo(728f, 426.65f, 728f, 407.82f)
                quadTo(728f, 389f, 714.82f, 376f)
                quadTo(701.65f, 363f, 682.82f, 363f)
                close()
                moveTo(287f, 617f)
                lineTo(347f, 617f)
                lineTo(347f, 513f)
                lineTo(451f, 513f)
                lineTo(451f, 453f)
                lineTo(347f, 453f)
                lineTo(347f, 349f)
                lineTo(287f, 349f)
                lineTo(287f, 453f)
                lineTo(183f, 453f)
                lineTo(183f, 513f)
                lineTo(287f, 513f)
                lineTo(287f, 617f)
                close()
            }
        }.build()
        return _VideogameAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideogameAssetOff: ImageVector? = null
