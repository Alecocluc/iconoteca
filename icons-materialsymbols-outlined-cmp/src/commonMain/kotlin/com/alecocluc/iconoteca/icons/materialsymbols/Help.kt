package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Help: ImageVector
    get() {
        if (_Help != null) {
            return _Help!!
        }
        _Help = ImageVector.Builder(
            name = "Help",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(511f, 702f)
                quadTo(522f, 691f, 522f, 675f)
                quadTo(522f, 659f, 511f, 648f)
                quadTo(500f, 637f, 484f, 637f)
                quadTo(468f, 637f, 457f, 648f)
                quadTo(446f, 659f, 446f, 675f)
                quadTo(446f, 691f, 457f, 702f)
                quadTo(468f, 713f, 484f, 713f)
                quadTo(500f, 713f, 511f, 702f)
                close()
                moveTo(449f, 567f)
                lineTo(508f, 567f)
                quadTo(508f, 541f, 514.5f, 519.5f)
                quadTo(521f, 498f, 555f, 470f)
                quadTo(586f, 444f, 599f, 419f)
                quadTo(612f, 394f, 612f, 364f)
                quadTo(612f, 311f, 577.5f, 279f)
                quadTo(543f, 247f, 486f, 247f)
                quadTo(437f, 247f, 399.5f, 271.5f)
                quadTo(362f, 296f, 345f, 339f)
                lineTo(398f, 359f)
                quadTo(409f, 331f, 431f, 315.5f)
                quadTo(453f, 300f, 483f, 300f)
                quadTo(517f, 300f, 538f, 318.5f)
                quadTo(559f, 337f, 559f, 366f)
                quadTo(559f, 388f, 546f, 407.5f)
                quadTo(533f, 427f, 508f, 448f)
                quadTo(478f, 474f, 463.5f, 499.5f)
                quadTo(449f, 525f, 449f, 567f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Help!!
    }

@Suppress("ObjectPropertyName")
private var _Help: ImageVector? = null
