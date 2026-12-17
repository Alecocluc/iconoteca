package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DomainVerification: ImageVector
    get() {
        if (_DomainVerification != null) {
            return _DomainVerification!!
        }
        _DomainVerification = ImageVector.Builder(
            name = "DomainVerification",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(438f, 560f)
                lineTo(584f, 414f)
                quadTo(593.13f, 405f, 606.07f, 405f)
                quadTo(619f, 405f, 628f, 414.1f)
                quadTo(637f, 423.21f, 637f, 436.1f)
                quadTo(637f, 449f, 628f, 458f)
                lineTo(459f, 627f)
                quadTo(450f, 636f, 438f, 636f)
                quadTo(426f, 636f, 417f, 627f)
                lineTo(332f, 542f)
                quadTo(323f, 532.87f, 323f, 519.93f)
                quadTo(323f, 507f, 332.1f, 498f)
                quadTo(341.21f, 489f, 354.1f, 489f)
                quadTo(367f, 489f, 376f, 498f)
                lineTo(438f, 560f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _DomainVerification!!
    }

@Suppress("ObjectPropertyName")
private var _DomainVerification: ImageVector? = null
