package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PersonAddDisabled: ImageVector
    get() {
        if (_PersonAddDisabled != null) {
            return _PersonAddDisabled!!
        }
        _PersonAddDisabled = ImageVector.Builder(
            name = "PersonAddDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(793f, 904f)
                lineTo(680f, 791f)
                lineTo(680f, 801f)
                lineTo(40f, 801f)
                lineTo(40f, 706f)
                quadTo(40f, 671f, 58f, 642.5f)
                quadTo(76f, 614f, 108f, 600f)
                quadTo(182f, 566f, 241f, 553f)
                quadTo(300f, 540f, 360f, 540f)
                quadTo(381f, 540f, 399f, 541f)
                quadTo(417f, 542f, 434f, 545f)
                lineTo(369f, 480f)
                lineTo(360f, 480f)
                quadTo(294f, 480f, 252f, 437.5f)
                quadTo(210f, 395f, 210f, 329f)
                lineTo(210f, 320f)
                lineTo(43f, 153f)
                lineTo(85f, 111f)
                lineTo(835f, 862f)
                lineTo(793f, 904f)
                close()
                moveTo(730f, 560f)
                lineTo(730f, 430f)
                lineTo(600f, 430f)
                lineTo(600f, 370f)
                lineTo(730f, 370f)
                lineTo(730f, 240f)
                lineTo(790f, 240f)
                lineTo(790f, 370f)
                lineTo(920f, 370f)
                lineTo(920f, 430f)
                lineTo(790f, 430f)
                lineTo(790f, 560f)
                lineTo(730f, 560f)
                close()
                moveTo(481f, 422f)
                lineTo(437f, 378f)
                quadTo(444f, 366f, 447f, 354.5f)
                quadTo(450f, 343f, 450f, 329f)
                quadTo(450f, 290f, 424.5f, 264.5f)
                quadTo(399f, 239f, 360f, 239f)
                quadTo(346f, 239f, 333.5f, 242.5f)
                quadTo(321f, 246f, 311f, 252f)
                lineTo(267f, 208f)
                quadTo(284f, 194f, 309f, 186.5f)
                quadTo(334f, 179f, 360f, 179f)
                quadTo(426f, 179f, 468f, 221f)
                quadTo(510f, 263f, 510f, 329f)
                quadTo(510f, 356f, 502.5f, 380.5f)
                quadTo(495f, 405f, 481f, 422f)
                close()
                moveTo(100f, 741f)
                lineTo(620f, 741f)
                lineTo(510f, 622f)
                quadTo(475f, 610f, 440f, 605f)
                quadTo(405f, 600f, 360f, 600f)
                quadTo(304f, 600f, 253.5f, 610f)
                quadTo(203f, 620f, 132f, 654f)
                quadTo(117f, 662f, 108.5f, 676f)
                quadTo(100f, 690f, 100f, 706f)
                lineTo(100f, 741f)
                close()
                moveTo(437f, 378f)
                close()
                moveTo(360f, 741f)
                close()
            }
        }.build()
        return _PersonAddDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAddDisabled: ImageVector? = null
