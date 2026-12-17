package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RequestPage: ImageVector
    get() {
        if (_RequestPage != null) {
            return _RequestPage!!
        }
        _RequestPage = ImageVector.Builder(
            name = "RequestPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 720f)
                lineTo(510f, 720f)
                lineTo(510f, 680f)
                lineTo(570f, 680f)
                quadTo(582.75f, 680f, 591.38f, 671.37f)
                quadTo(600f, 662.75f, 600f, 650f)
                lineTo(600f, 520f)
                quadTo(600f, 507.25f, 591.38f, 498.62f)
                quadTo(582.75f, 490f, 570f, 490f)
                lineTo(420f, 490f)
                lineTo(420f, 420f)
                lineTo(600f, 420f)
                lineTo(600f, 360f)
                lineTo(510f, 360f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                lineTo(450f, 360f)
                lineTo(390f, 360f)
                quadTo(377.25f, 360f, 368.63f, 368.62f)
                quadTo(360f, 377.25f, 360f, 390f)
                lineTo(360f, 520f)
                quadTo(360f, 532.75f, 368.63f, 541.37f)
                quadTo(377.25f, 550f, 390f, 550f)
                lineTo(540f, 550f)
                lineTo(540f, 620f)
                lineTo(360f, 620f)
                lineTo(360f, 680f)
                lineTo(450f, 680f)
                lineTo(450f, 720f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(561f, 80f)
                lineTo(800f, 319f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 346f)
                lineTo(534f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _RequestPage!!
    }

@Suppress("ObjectPropertyName")
private var _RequestPage: ImageVector? = null
