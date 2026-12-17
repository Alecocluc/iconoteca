package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RssFeed: ImageVector
    get() {
        if (_RssFeed != null) {
            return _RssFeed!!
        }
        _RssFeed = ImageVector.Builder(
            name = "RssFeed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142f, 818f)
                quadTo(120f, 796f, 120f, 765f)
                quadTo(120f, 734f, 142f, 712f)
                quadTo(164f, 690f, 195f, 690f)
                quadTo(226f, 690f, 248f, 712f)
                quadTo(270f, 734f, 270f, 765f)
                quadTo(270f, 796f, 248f, 818f)
                quadTo(226f, 840f, 195f, 840f)
                quadTo(164f, 840f, 142f, 818f)
                close()
                moveTo(755f, 840f)
                quadTo(735f, 840f, 722.5f, 826f)
                quadTo(710f, 812f, 708f, 792f)
                quadTo(699f, 683f, 654f, 589f)
                quadTo(609f, 495f, 537f, 423f)
                quadTo(465f, 351f, 371f, 306f)
                quadTo(277f, 261f, 168f, 252f)
                quadTo(148f, 250f, 134f, 237.5f)
                quadTo(120f, 225f, 120f, 205f)
                quadTo(120f, 185f, 135f, 172.5f)
                quadTo(150f, 160f, 170f, 162f)
                quadTo(297f, 171f, 406.5f, 222.5f)
                quadTo(516f, 274f, 601f, 359f)
                quadTo(686f, 444f, 737.5f, 553.5f)
                quadTo(789f, 663f, 798f, 790f)
                quadTo(800f, 810f, 787.5f, 825f)
                quadTo(775f, 840f, 755f, 840f)
                close()
                moveTo(497f, 840f)
                quadTo(478f, 840f, 464.5f, 826.5f)
                quadTo(451f, 813f, 449f, 793f)
                quadTo(441f, 736f, 417f, 687f)
                quadTo(393f, 638f, 355f, 600f)
                quadTo(317f, 562f, 269.5f, 536.5f)
                quadTo(222f, 511f, 166f, 503f)
                quadTo(147f, 500f, 133.5f, 487f)
                quadTo(120f, 474f, 120f, 455f)
                quadTo(120f, 436f, 133.5f, 423f)
                quadTo(147f, 410f, 165f, 412f)
                quadTo(240f, 420f, 304.5f, 452.5f)
                quadTo(369f, 485f, 419f, 536f)
                quadTo(469f, 587f, 500.5f, 653.5f)
                quadTo(532f, 720f, 540f, 795f)
                quadTo(542f, 814f, 529f, 827f)
                quadTo(516f, 840f, 497f, 840f)
                close()
            }
        }.build()
        return _RssFeed!!
    }

@Suppress("ObjectPropertyName")
private var _RssFeed: ImageVector? = null
