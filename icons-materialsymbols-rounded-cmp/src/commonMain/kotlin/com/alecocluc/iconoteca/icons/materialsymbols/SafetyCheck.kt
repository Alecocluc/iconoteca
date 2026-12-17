package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SafetyCheck: ImageVector
    get() {
        if (_SafetyCheck != null) {
            return _SafetyCheck!!
        }
        _SafetyCheck = ImageVector.Builder(
            name = "SafetyCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(616f, 615f)
                quadTo(673f, 558f, 673f, 479f)
                quadTo(673f, 400f, 616f, 343f)
                quadTo(559f, 286f, 480f, 286f)
                quadTo(401f, 286f, 344f, 343f)
                quadTo(287f, 400f, 287f, 479f)
                quadTo(287f, 558f, 344f, 615f)
                quadTo(401f, 672f, 480f, 672f)
                quadTo(559f, 672f, 616f, 615f)
                close()
                moveTo(497f, 477f)
                lineTo(566f, 540f)
                quadTo(572f, 545f, 572.5f, 553f)
                quadTo(573f, 561f, 567f, 567f)
                quadTo(562f, 572f, 554.5f, 572.5f)
                quadTo(547f, 573f, 541f, 568f)
                lineTo(465f, 498f)
                quadTo(460f, 493f, 457.5f, 487.5f)
                quadTo(455f, 482f, 455f, 476f)
                lineTo(455f, 374f)
                quadTo(455f, 365f, 461f, 359f)
                quadTo(467f, 353f, 476f, 353f)
                quadTo(485f, 353f, 491f, 359f)
                quadTo(497f, 365f, 497f, 374f)
                lineTo(497f, 477f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _SafetyCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheck: ImageVector? = null
