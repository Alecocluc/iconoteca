package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LabProfile: ImageVector
    get() {
        if (_LabProfile != null) {
            return _LabProfile!!
        }
        _LabProfile = ImageVector.Builder(
            name = "LabProfile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 470f)
                lineTo(320f, 410f)
                lineTo(640f, 410f)
                lineTo(640f, 470f)
                lineTo(320f, 470f)
                close()
                moveTo(320f, 310f)
                lineTo(320f, 250f)
                lineTo(640f, 250f)
                lineTo(640f, 310f)
                lineTo(320f, 310f)
                close()
                moveTo(220f, 570f)
                lineTo(540f, 570f)
                quadTo(566.43f, 570f, 589.22f, 582f)
                quadTo(612f, 594f, 628f, 614f)
                lineTo(740f, 760f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 570f)
                close()
                moveTo(220f, 820f)
                lineTo(710f, 820f)
                lineTo(581f, 651f)
                quadTo(573.43f, 641.12f, 562.72f, 635.56f)
                quadTo(552f, 630f, 540f, 630f)
                lineTo(220f, 630f)
                lineTo(220f, 820f)
                close()
                moveTo(740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 630f)
                lineTo(220f, 570f)
                lineTo(220f, 630f)
                close()
            }
        }.build()
        return _LabProfile!!
    }

@Suppress("ObjectPropertyName")
private var _LabProfile: ImageVector? = null
