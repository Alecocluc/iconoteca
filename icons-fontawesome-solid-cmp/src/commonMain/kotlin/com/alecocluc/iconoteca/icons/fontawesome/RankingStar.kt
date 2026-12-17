package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RankingStar: ImageVector
    get() {
        if (_RankingStar != null) {
            return _RankingStar!!
        }
        _RankingStar = ImageVector.Builder(
            name = "RankingStar",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(321.8f, 54.1f)
                lineTo(298.2f, 6.3f)
                curveToRelative(-3.9f, -8.3f, -16.1f, -8.6f, -20.4f, 0f)
                lineToRelative(-23.6f, 47.8f)
                lineToRelative(-52.3f, 7.5f)
                curveToRelative(-9.3f, 1.4f, -13.3f, 12.9f, -6.4f, 19.8f)
                lineToRelative(38f, 37f)
                lineToRelative(-9f, 52.1f)
                curveToRelative(-1.4f, 9.3f, 8.2f, 16.5f, 16.8f, 12.2f)
                lineToRelative(46.9f, -24.8f)
                lineToRelative(46.6f, 24.4f)
                curveToRelative(8.6f, 4.3f, 18.3f, -2.9f, 16.8f, -12.2f)
                lineToRelative(-9f, -52.1f)
                lineToRelative(38f, -36.6f)
                curveToRelative(6.8f, -6.8f, 2.9f, -18.3f, -6.4f, -19.8f)
                lineToRelative(-52.3f, -7.5f)
                close()
                moveTo(256f, 256f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(48f, 320f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(416f, 432f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                close()
            }
        }.build()
        return _RankingStar!!
    }

@Suppress("ObjectPropertyName")
private var _RankingStar: ImageVector? = null
