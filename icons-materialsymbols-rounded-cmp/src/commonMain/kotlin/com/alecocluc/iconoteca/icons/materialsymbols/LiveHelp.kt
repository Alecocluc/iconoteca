package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LiveHelp: ImageVector
    get() {
        if (_LiveHelp != null) {
            return _LiveHelp!!
        }
        _LiveHelp = ImageVector.Builder(
            name = "LiveHelp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 781.5f)
                quadTo(120f, 763f, 120f, 740f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(803f, 80f, 821.5f, 98f)
                quadTo(840f, 116f, 840f, 140f)
                lineTo(840f, 740f)
                quadTo(840f, 763f, 821.5f, 781.5f)
                quadTo(803f, 800f, 780f, 800f)
                lineTo(600f, 800f)
                lineTo(501f, 899f)
                quadTo(492f, 908f, 480f, 908f)
                quadTo(468f, 908f, 459f, 899f)
                lineTo(360f, 800f)
                close()
                moveTo(180f, 740f)
                lineTo(384f, 740f)
                lineTo(480f, 836f)
                lineTo(576f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 740f)
                close()
                moveTo(480f, 443f)
                close()
                moveTo(486.03f, 675f)
                quadTo(502f, 675f, 513f, 663.97f)
                quadTo(524f, 652.94f, 524f, 636.97f)
                quadTo(524f, 621f, 512.97f, 610f)
                quadTo(501.94f, 599f, 485.97f, 599f)
                quadTo(470f, 599f, 459f, 610.03f)
                quadTo(448f, 621.06f, 448f, 637.03f)
                quadTo(448f, 653f, 459.03f, 664f)
                quadTo(470.06f, 675f, 486.03f, 675f)
                close()
                moveTo(557f, 321.6f)
                quadTo(557f, 342f, 546f, 360.5f)
                quadTo(535f, 379f, 509f, 404f)
                quadTo(491f, 421f, 480.5f, 434f)
                quadTo(470f, 447f, 464f, 460f)
                quadTo(460f, 468f, 458f, 477.5f)
                quadTo(456f, 487f, 454f, 498f)
                quadTo(452f, 509f, 460.5f, 518f)
                quadTo(469f, 527f, 481.29f, 527f)
                quadTo(492.04f, 527f, 500.48f, 519.16f)
                quadTo(508.93f, 511.32f, 512f, 498f)
                quadTo(516f, 481f, 525.5f, 466.5f)
                quadTo(535f, 452f, 555f, 432f)
                quadTo(588f, 399f, 601f, 373.5f)
                quadTo(614f, 348f, 614f, 319.7f)
                quadTo(614f, 267f, 580.18f, 236f)
                quadTo(546.37f, 205f, 488f, 205f)
                quadTo(445f, 205f, 412f, 222.94f)
                quadTo(379f, 240.89f, 359f, 273f)
                quadTo(353f, 283f, 357.5f, 293f)
                quadTo(362f, 303f, 373.41f, 308f)
                quadTo(384f, 313f, 394.5f, 309.5f)
                quadTo(405f, 306f, 413f, 297f)
                quadTo(427f, 280f, 446f, 271f)
                quadTo(465f, 262f, 488f, 262f)
                quadTo(520f, 262f, 538.5f, 278f)
                quadTo(557f, 294f, 557f, 321.6f)
                close()
            }
        }.build()
        return _LiveHelp!!
    }

@Suppress("ObjectPropertyName")
private var _LiveHelp: ImageVector? = null
