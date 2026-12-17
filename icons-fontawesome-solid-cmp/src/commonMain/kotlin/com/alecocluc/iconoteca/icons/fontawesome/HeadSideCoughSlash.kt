package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeadSideCoughSlash: ImageVector
    get() {
        if (_HeadSideCoughSlash != null) {
            return _HeadSideCoughSlash!!
        }
        _HeadSideCoughSlash = ImageVector.Builder(
            name = "HeadSideCoughSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, -24.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineTo(41f, 537.1f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(25f, -25f)
                lineToRelative(0f, -447.2f)
                curveToRelative(0f, -15f, 10.5f, -28.3f, 25.4f, -29.8f)
                curveToRelative(7.4f, -0.7f, 14.9f, -1.1f, 22.6f, -1.1f)
                curveToRelative(112.7f, 0f, 206f, 83.3f, 221.7f, 191.7f)
                curveToRelative(0.4f, 3f, 1.7f, 5.9f, 3.6f, 8.3f)
                lineToRelative(2.2f, 2.6f)
                lineToRelative(227.5f, -227.5f)
                close()
                moveTo(133.8f, 512f)
                lineTo(288f, 357.8f)
                lineTo(288f, 416f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-58.2f, 0f)
                close()
                moveTo(176f, 224f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(336f, 40f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveToRelative(-88f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(-64f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(24f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveToRelative(-88f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _HeadSideCoughSlash!!
    }

@Suppress("ObjectPropertyName")
private var _HeadSideCoughSlash: ImageVector? = null
