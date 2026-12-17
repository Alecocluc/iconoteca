package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FindInPage: ImageVector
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
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(565f, 80f)
                quadTo(578.28f, 80f, 590.08f, 85.43f)
                quadTo(601.89f, 90.86f, 610f, 101f)
                lineTo(785f, 302f)
                quadTo(793f, 310f, 796.5f, 320.08f)
                quadTo(800f, 330.15f, 800f, 341f)
                lineTo(800f, 812f)
                quadTo(800f, 832.11f, 781.5f, 839.55f)
                quadTo(763f, 847f, 749f, 833f)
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
                lineTo(640f, 820f)
                quadTo(654.5f, 820f, 661.75f, 829.32f)
                quadTo(669f, 838.64f, 669f, 849.82f)
                quadTo(669f, 861f, 661.75f, 870.5f)
                quadTo(654.5f, 880f, 640f, 880f)
                lineTo(220f, 880f)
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
