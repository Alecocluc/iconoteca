package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FindInPage: ImageVector
    get() {
        if (_FindInPage != null) {
            return _FindInPage!!
        }
        _FindInPage = ImageVector.Builder(
            name = "FindInPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(652f, 820f)
                lineTo(712f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(592f, 80f)
                lineTo(800f, 319f)
                lineTo(800f, 806f)
                quadTo(800f, 820f, 792.5f, 834.5f)
                quadTo(785f, 849f, 774f, 858f)
                lineTo(562f, 646f)
                quadTo(542f, 658f, 522.32f, 663f)
                quadTo(502.63f, 668f, 480f, 668f)
                quadTo(418f, 668f, 375.5f, 625.5f)
                quadTo(333f, 583f, 333f, 521f)
                quadTo(333f, 459f, 375.5f, 416.5f)
                quadTo(418f, 374f, 480f, 374f)
                quadTo(542f, 374f, 584.5f, 416.5f)
                quadTo(627f, 459f, 627f, 521f)
                quadTo(627f, 544f, 620.5f, 565f)
                quadTo(614f, 586f, 601f, 602f)
                lineTo(740f, 741f)
                lineTo(740f, 338f)
                lineTo(568f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(652f, 820f)
                close()
                moveTo(542.5f, 578.5f)
                quadTo(567f, 549f, 567f, 510f)
                quadTo(567f, 477f, 541f, 455.5f)
                quadTo(515f, 434f, 480f, 434f)
                quadTo(445f, 434f, 419f, 455.5f)
                quadTo(393f, 477f, 393f, 510f)
                quadTo(393f, 549f, 417.5f, 578.5f)
                quadTo(442f, 608f, 480f, 608f)
                quadTo(518f, 608f, 542.5f, 578.5f)
                close()
                moveTo(480f, 510f)
                close()
                moveTo(480f, 510f)
                close()
            }
        }.build()
        return _FindInPage!!
    }

@Suppress("ObjectPropertyName")
private var _FindInPage: ImageVector? = null
