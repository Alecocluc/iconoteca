package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Campaign: ImageVector
    get() {
        if (_Campaign != null) {
            return _Campaign!!
        }
        _Campaign = ImageVector.Builder(
            name = "Campaign",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 510f)
                lineTo(730f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(730f, 510f)
                close()
                moveTo(780f, 800f)
                lineTo(659f, 710f)
                lineTo(695f, 662f)
                lineTo(816f, 752f)
                lineTo(780f, 800f)
                close()
                moveTo(698f, 297f)
                lineTo(662f, 249f)
                lineTo(780f, 160f)
                lineTo(816f, 208f)
                lineTo(698f, 297f)
                close()
                moveTo(210f, 760f)
                lineTo(210f, 600f)
                lineTo(140f, 600f)
                quadTo(115.25f, 600f, 97.63f, 582.37f)
                quadTo(80f, 564.75f, 80f, 540f)
                lineTo(80f, 420f)
                quadTo(80f, 395.25f, 97.63f, 377.62f)
                quadTo(115.25f, 360f, 140f, 360f)
                lineTo(320f, 360f)
                lineTo(520f, 240f)
                lineTo(520f, 720f)
                lineTo(320f, 600f)
                lineTo(270f, 600f)
                lineTo(270f, 760f)
                lineTo(210f, 760f)
                close()
                moveTo(460f, 614f)
                lineTo(460f, 346f)
                lineTo(336f, 420f)
                lineTo(140f, 420f)
                lineTo(140f, 540f)
                lineTo(336f, 540f)
                lineTo(460f, 614f)
                close()
                moveTo(560f, 614f)
                lineTo(560f, 346f)
                quadTo(587f, 370f, 603.5f, 404.5f)
                quadTo(620f, 439f, 620f, 480f)
                quadTo(620f, 521f, 603.5f, 555.5f)
                quadTo(587f, 590f, 560f, 614f)
                close()
                moveTo(300f, 480f)
                close()
            }
        }.build()
        return _Campaign!!
    }

@Suppress("ObjectPropertyName")
private var _Campaign: ImageVector? = null
