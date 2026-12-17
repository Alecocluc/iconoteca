package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MoonStars: ImageVector
    get() {
        if (_MoonStars != null) {
            return _MoonStars!!
        }
        _MoonStars = ImageVector.Builder(
            name = "MoonStars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(614f, 292f)
                lineTo(508f, 186f)
                lineTo(614f, 80f)
                lineTo(720f, 186f)
                lineTo(614f, 292f)
                close()
                moveTo(814f, 412f)
                lineTo(748f, 346f)
                lineTo(814f, 280f)
                lineTo(880f, 346f)
                lineTo(814f, 412f)
                close()
                moveTo(483f, 880f)
                quadTo(399f, 880f, 325.5f, 848f)
                quadTo(252f, 816f, 197.5f, 761.5f)
                quadTo(143f, 707f, 111f, 633.5f)
                quadTo(79f, 560f, 79f, 476f)
                quadTo(79f, 330f, 172f, 218.5f)
                quadTo(265f, 107f, 409f, 80f)
                quadTo(391f, 178f, 420f, 272.63f)
                quadTo(449f, 367.27f, 520f, 438.37f)
                quadTo(591f, 509.47f, 685.5f, 538.51f)
                quadTo(780f, 567.55f, 879f, 549.53f)
                quadTo(853f, 693.73f, 741f, 786.87f)
                quadTo(629f, 880f, 483f, 880f)
                close()
                moveTo(483f, 820f)
                quadTo(583f, 820f, 665f, 763f)
                quadTo(747f, 706f, 797f, 618f)
                quadTo(707f, 610f, 624f, 576.5f)
                quadTo(541f, 543f, 477.5f, 480f)
                quadTo(414f, 417f, 381f, 334.5f)
                quadTo(348f, 252f, 340f, 163f)
                quadTo(252f, 211f, 195.5f, 293.5f)
                quadTo(139f, 376f, 139f, 476f)
                quadTo(139f, 619.33f, 239.33f, 719.67f)
                quadTo(339.67f, 820f, 483f, 820f)
                close()
                moveTo(477f, 480f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
