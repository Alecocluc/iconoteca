package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SmokeFree: ImageVector
    get() {
        if (_SmokeFree != null) {
            return _SmokeFree!!
        }
        _SmokeFree = ImageVector.Builder(
            name = "SmokeFree",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(843f, 904f)
                lineTo(562f, 623f)
                lineTo(75f, 623f)
                lineTo(75f, 523f)
                lineTo(462f, 523f)
                lineTo(69f, 130f)
                lineTo(112f, 87f)
                lineTo(886f, 861f)
                lineTo(843f, 904f)
                close()
                moveTo(733f, 623f)
                lineTo(730f, 620f)
                lineTo(730f, 523f)
                lineTo(780f, 523f)
                lineTo(780f, 623f)
                lineTo(733f, 623f)
                close()
                moveTo(825f, 623f)
                lineTo(825f, 523f)
                lineTo(875f, 523f)
                lineTo(875f, 623f)
                lineTo(825f, 623f)
                close()
                moveTo(685f, 575f)
                lineTo(633f, 523f)
                lineTo(685f, 523f)
                lineTo(685f, 575f)
                close()
                moveTo(730f, 478f)
                lineTo(730f, 422f)
                quadTo(730f, 380f, 705.5f, 356f)
                quadTo(681f, 332f, 646f, 332f)
                lineTo(575f, 332f)
                quadTo(521f, 332f, 484.5f, 290.5f)
                quadTo(448f, 249f, 448f, 195f)
                quadTo(448f, 141f, 484.5f, 104.5f)
                quadTo(521f, 68f, 575f, 68f)
                lineTo(575f, 118f)
                quadTo(540f, 118f, 519f, 139f)
                quadTo(498f, 160f, 498f, 195f)
                quadTo(498f, 230f, 519f, 256f)
                quadTo(540f, 282f, 575f, 282f)
                lineTo(646f, 282f)
                quadTo(700f, 282f, 740f, 319f)
                quadTo(780f, 356f, 780f, 410f)
                lineTo(780f, 478f)
                lineTo(730f, 478f)
                close()
                moveTo(825f, 478f)
                lineTo(825f, 378f)
                quadTo(825f, 303f, 775f, 255f)
                quadTo(725f, 207f, 650f, 207f)
                lineTo(650f, 157f)
                quadTo(685f, 157f, 706f, 133f)
                quadTo(727f, 109f, 727f, 75f)
                lineTo(777f, 75f)
                quadTo(777f, 108f, 764.5f, 132f)
                quadTo(752f, 156f, 732f, 173f)
                quadTo(790f, 193f, 832.5f, 248f)
                quadTo(875f, 303f, 875f, 378f)
                lineTo(875f, 478f)
                lineTo(825f, 478f)
                close()
            }
        }.build()
        return _SmokeFree!!
    }

@Suppress("ObjectPropertyName")
private var _SmokeFree: ImageVector? = null
