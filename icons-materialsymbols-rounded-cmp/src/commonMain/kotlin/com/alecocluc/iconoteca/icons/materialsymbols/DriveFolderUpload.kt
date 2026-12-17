package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DriveFolderUpload: ImageVector
    get() {
        if (_DriveFolderUpload != null) {
            return _DriveFolderUpload!!
        }
        _DriveFolderUpload = ImageVector.Builder(
            name = "DriveFolderUpload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(501.5f, 671.37f)
                quadTo(510f, 662.75f, 510f, 650f)
                lineTo(510f, 453f)
                lineTo(563f, 506f)
                quadTo(572f, 515f, 584f, 515f)
                quadTo(596f, 515f, 605f, 506f)
                quadTo(614f, 497f, 614f, 485f)
                quadTo(614f, 473f, 605f, 464f)
                lineTo(501f, 360f)
                quadTo(492f, 351f, 480f, 351f)
                quadTo(468f, 351f, 459f, 360f)
                lineTo(355f, 464f)
                quadTo(346f, 473f, 346f, 485f)
                quadTo(346f, 497f, 355f, 506f)
                quadTo(364f, 515f, 376f, 515f)
                quadTo(388f, 515f, 397f, 506f)
                lineTo(450f, 453f)
                lineTo(450f, 650f)
                quadTo(450f, 662.75f, 458.68f, 671.37f)
                quadTo(467.35f, 680f, 480.18f, 680f)
                quadTo(493f, 680f, 501.5f, 671.37f)
                close()
            }
        }.build()
        return _DriveFolderUpload!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFolderUpload: ImageVector? = null
