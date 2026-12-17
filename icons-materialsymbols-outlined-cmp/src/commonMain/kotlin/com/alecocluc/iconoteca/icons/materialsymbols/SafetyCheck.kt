package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SafetyCheck: ImageVector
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
                moveTo(554f, 580f)
                lineTo(455f, 489f)
                lineTo(455f, 353f)
                lineTo(497f, 353f)
                lineTo(497f, 477f)
                lineTo(581f, 553f)
                lineTo(554f, 580f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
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
