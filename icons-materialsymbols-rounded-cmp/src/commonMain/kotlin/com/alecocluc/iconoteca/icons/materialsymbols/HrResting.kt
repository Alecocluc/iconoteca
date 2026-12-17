package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HrResting: ImageVector
    get() {
        if (_HrResting != null) {
            return _HrResting!!
        }
        _HrResting = ImageVector.Builder(
            name = "HrResting",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(217f, 456f)
                quadTo(188f, 429f, 174.5f, 392f)
                quadTo(161f, 355f, 161f, 316f)
                quadTo(161f, 235f, 216.5f, 177.5f)
                quadTo(272f, 120f, 352f, 120f)
                quadTo(388f, 120f, 421f, 133f)
                quadTo(454f, 146f, 480f, 171f)
                quadTo(506f, 146f, 539f, 133f)
                quadTo(572f, 120f, 608f, 120f)
                quadTo(689f, 120f, 744.5f, 178f)
                quadTo(800f, 236f, 800f, 317f)
                quadTo(800f, 356f, 785.5f, 391.5f)
                quadTo(771f, 427f, 744f, 455f)
                lineTo(535f, 658f)
                quadTo(524f, 669f, 510f, 674.5f)
                quadTo(496f, 680f, 480f, 680f)
                quadTo(464f, 680f, 450f, 674.5f)
                quadTo(436f, 669f, 425f, 658f)
                lineTo(217f, 456f)
                close()
                moveTo(259f, 414f)
                lineTo(480f, 628f)
                lineTo(703f, 413f)
                quadTo(723f, 394f, 732f, 368.92f)
                quadTo(741f, 343.83f, 741f, 317f)
                quadTo(741f, 261f, 702.68f, 221f)
                quadTo(664.36f, 181f, 608.94f, 181f)
                quadTo(583f, 181f, 558.84f, 191.05f)
                quadTo(534.68f, 201.09f, 517f, 220f)
                lineTo(495f, 242f)
                quadTo(491.92f, 245f, 488.07f, 246.5f)
                quadTo(484.22f, 248f, 480.11f, 248f)
                quadTo(476f, 248f, 472.5f, 246.5f)
                quadTo(469f, 245f, 466f, 242f)
                lineTo(444f, 220f)
                quadTo(424.8f, 201.18f, 401.4f, 190.59f)
                quadTo(378f, 180f, 352f, 180f)
                quadTo(297.03f, 180f, 259.01f, 220f)
                quadTo(221f, 260f, 220f, 316f)
                quadTo(220f, 343.12f, 229.5f, 369.06f)
                quadTo(239f, 395f, 259f, 414f)
                close()
                moveTo(480f, 404f)
                close()
            }
        }.build()
        return _HrResting!!
    }

@Suppress("ObjectPropertyName")
private var _HrResting: ImageVector? = null
