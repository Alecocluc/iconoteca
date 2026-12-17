package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ContactPage: ImageVector
    get() {
        if (_ContactPage != null) {
            return _ContactPage!!
        }
        _ContactPage = ImageVector.Builder(
            name = "ContactPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 560f)
                quadTo(513f, 560f, 536.5f, 536.5f)
                quadTo(560f, 513f, 560f, 480f)
                quadTo(560f, 447f, 536.5f, 423.5f)
                quadTo(513f, 400f, 480f, 400f)
                quadTo(447f, 400f, 423.5f, 423.5f)
                quadTo(400f, 447f, 400f, 480f)
                quadTo(400f, 513f, 423.5f, 536.5f)
                quadTo(447f, 560f, 480f, 560f)
                close()
                moveTo(320f, 720f)
                lineTo(640f, 720f)
                lineTo(640f, 697f)
                quadTo(640f, 673f, 627f, 653f)
                quadTo(614f, 633f, 591f, 623f)
                quadTo(565f, 612f, 537f, 606f)
                quadTo(509f, 600f, 480f, 600f)
                quadTo(451f, 600f, 423f, 606f)
                quadTo(395f, 612f, 369f, 623f)
                quadTo(346f, 633f, 333f, 653f)
                quadTo(320f, 673f, 320f, 697f)
                lineTo(320f, 720f)
                close()
                moveTo(800f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(561f, 80f)
                lineTo(800f, 319f)
                lineTo(800f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 346f)
                lineTo(534f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _ContactPage!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPage: ImageVector? = null
