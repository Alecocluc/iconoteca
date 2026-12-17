package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeAppLogo: ImageVector
    get() {
        if (_HomeAppLogo != null) {
            return _HomeAppLogo!!
        }
        _HomeAppLogo = ImageVector.Builder(
            name = "HomeAppLogo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 530f)
                close()
                moveTo(233f, 840f)
                quadTo(185.92f, 840f, 152.96f, 807.04f)
                quadTo(120f, 774.08f, 120f, 727f)
                lineTo(120f, 480f)
                quadTo(120f, 457.41f, 128.49f, 436.71f)
                quadTo(136.97f, 416f, 153f, 400f)
                lineTo(401f, 153f)
                quadTo(418f, 136f, 438.51f, 128f)
                quadTo(459.03f, 120f, 480f, 120f)
                quadTo(501.65f, 120f, 522.35f, 128.01f)
                quadTo(543.06f, 136.03f, 560f, 153f)
                lineTo(807f, 400f)
                quadTo(823.03f, 416f, 831.51f, 436.71f)
                quadTo(840f, 457.41f, 840f, 480f)
                lineTo(840f, 727f)
                quadTo(840f, 774.08f, 807.33f, 807.04f)
                quadTo(774.67f, 840f, 728f, 840f)
                lineTo(233f, 840f)
                close()
                moveTo(233f, 780f)
                lineTo(728f, 780f)
                quadTo(750.1f, 780f, 765.05f, 764.5f)
                quadTo(780f, 749f, 780f, 727f)
                lineTo(780f, 480f)
                quadTo(780f, 469.09f, 776.5f, 459.55f)
                quadTo(773f, 450f, 765f, 442f)
                lineTo(599f, 276f)
                lineTo(523f, 352f)
                lineTo(675f, 505f)
                lineTo(675f, 675f)
                lineTo(285f, 675f)
                lineTo(285f, 505f)
                lineTo(556f, 234f)
                lineTo(516.94f, 195.43f)
                quadTo(506.53f, 185.14f, 496.76f, 182.57f)
                quadTo(487f, 180f, 480.5f, 180f)
                quadTo(474f, 180f, 463.5f, 182.5f)
                quadTo(453f, 185f, 443f, 195f)
                lineTo(196f, 442f)
                quadTo(188f, 450.14f, 184f, 459.64f)
                quadTo(180f, 469.14f, 180f, 480f)
                lineTo(180f, 727f)
                quadTo(180f, 749f, 195.5f, 764.5f)
                quadTo(211f, 780f, 233f, 780f)
                close()
                moveTo(345f, 615f)
                lineTo(615f, 615f)
                lineTo(615f, 530f)
                lineTo(480f, 395f)
                lineTo(345f, 530f)
                lineTo(345f, 615f)
                close()
            }
        }.build()
        return _HomeAppLogo!!
    }

@Suppress("ObjectPropertyName")
private var _HomeAppLogo: ImageVector? = null
