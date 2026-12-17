package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Kettle: ImageVector
    get() {
        if (_Kettle != null) {
            return _Kettle!!
        }
        _Kettle = ImageVector.Builder(
            name = "Kettle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 700f)
                lineTo(250f, 227f)
                lineTo(176f, 128f)
                quadTo(165f, 113f, 173.19f, 96.5f)
                quadTo(181.38f, 80f, 200f, 80f)
                lineTo(653f, 80f)
                quadTo(680.85f, 80f, 700.43f, 99.57f)
                quadTo(720f, 119.15f, 720f, 147f)
                lineTo(720f, 210f)
                lineTo(820f, 210f)
                quadTo(844.75f, 210f, 862.38f, 227.62f)
                quadTo(880f, 245.25f, 880f, 270f)
                lineTo(880f, 490f)
                quadTo(880f, 514.75f, 862.38f, 532.37f)
                quadTo(844.75f, 550f, 820f, 550f)
                lineTo(720f, 550f)
                lineTo(720f, 700f)
                quadTo(720f, 724.75f, 702.38f, 742.37f)
                quadTo(684.75f, 760f, 660f, 760f)
                lineTo(310f, 760f)
                quadTo(285.25f, 760f, 267.63f, 742.37f)
                quadTo(250f, 724.75f, 250f, 700f)
                close()
                moveTo(310f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 140f)
                lineTo(260f, 140f)
                lineTo(310f, 205f)
                lineTo(310f, 700f)
                close()
                moveTo(720f, 490f)
                lineTo(820f, 490f)
                lineTo(820f, 270f)
                lineTo(720f, 270f)
                lineTo(720f, 490f)
                close()
                moveTo(514.5f, 214.58f)
                quadTo(500f, 229.17f, 500f, 250f)
                lineTo(500f, 590f)
                quadTo(500f, 610.83f, 514.62f, 625.42f)
                quadTo(529.24f, 640f, 550.12f, 640f)
                quadTo(571f, 640f, 585.5f, 625.42f)
                quadTo(600f, 610.83f, 600f, 590f)
                lineTo(600f, 250f)
                quadTo(600f, 229.17f, 585.38f, 214.58f)
                quadTo(570.76f, 200f, 549.88f, 200f)
                quadTo(529f, 200f, 514.5f, 214.58f)
                close()
                moveTo(150f, 880f)
                quadTo(137.25f, 880f, 128.63f, 871.32f)
                quadTo(120f, 862.65f, 120f, 849.82f)
                quadTo(120f, 837f, 128.63f, 828.5f)
                quadTo(137.25f, 820f, 150f, 820f)
                lineTo(810f, 820f)
                quadTo(822.75f, 820f, 831.38f, 828.68f)
                quadTo(840f, 837.35f, 840f, 850.18f)
                quadTo(840f, 863f, 831.38f, 871.5f)
                quadTo(822.75f, 880f, 810f, 880f)
                lineTo(150f, 880f)
                close()
                moveTo(460f, 420f)
                close()
            }
        }.build()
        return _Kettle!!
    }

@Suppress("ObjectPropertyName")
private var _Kettle: ImageVector? = null
