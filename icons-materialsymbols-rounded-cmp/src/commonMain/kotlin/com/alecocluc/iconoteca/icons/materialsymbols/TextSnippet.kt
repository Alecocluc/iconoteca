package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TextSnippet: ImageVector
    get() {
        if (_TextSnippet != null) {
            return _TextSnippet!!
        }
        _TextSnippet = ImageVector.Builder(
            name = "TextSnippet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 405f)
                lineTo(555f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(555f, 120f)
                quadTo(567.44f, 120f, 578.72f, 125f)
                quadTo(590f, 130f, 598f, 138f)
                lineTo(822f, 362f)
                quadTo(830f, 370f, 835f, 381.28f)
                quadTo(840f, 392.56f, 840f, 405f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(309f, 669f)
                lineTo(651f, 669f)
                quadTo(663.75f, 669f, 672.38f, 660.32f)
                quadTo(681f, 651.65f, 681f, 638.82f)
                quadTo(681f, 626f, 672.38f, 617.5f)
                quadTo(663.75f, 609f, 651f, 609f)
                lineTo(309f, 609f)
                quadTo(296.25f, 609f, 287.63f, 617.68f)
                quadTo(279f, 626.35f, 279f, 639.18f)
                quadTo(279f, 652f, 287.63f, 660.5f)
                quadTo(296.25f, 669f, 309f, 669f)
                close()
                moveTo(309f, 510f)
                lineTo(651f, 510f)
                quadTo(663.75f, 510f, 672.38f, 501.32f)
                quadTo(681f, 492.65f, 681f, 479.82f)
                quadTo(681f, 467f, 672.38f, 458.5f)
                quadTo(663.75f, 450f, 651f, 450f)
                lineTo(309f, 450f)
                quadTo(296.25f, 450f, 287.63f, 458.68f)
                quadTo(279f, 467.35f, 279f, 480.18f)
                quadTo(279f, 493f, 287.63f, 501.5f)
                quadTo(296.25f, 510f, 309f, 510f)
                close()
                moveTo(309f, 351f)
                lineTo(525f, 351f)
                quadTo(537.75f, 351f, 546.38f, 342.32f)
                quadTo(555f, 333.65f, 555f, 320.82f)
                quadTo(555f, 308f, 546.38f, 299.5f)
                quadTo(537.75f, 291f, 525f, 291f)
                lineTo(309f, 291f)
                quadTo(296.25f, 291f, 287.63f, 299.68f)
                quadTo(279f, 308.35f, 279f, 321.18f)
                quadTo(279f, 334f, 287.63f, 342.5f)
                quadTo(296.25f, 351f, 309f, 351f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _TextSnippet!!
    }

@Suppress("ObjectPropertyName")
private var _TextSnippet: ImageVector? = null
