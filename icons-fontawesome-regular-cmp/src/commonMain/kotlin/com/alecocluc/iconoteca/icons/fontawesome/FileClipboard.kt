package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileClipboard: ImageVector
    get() {
        if (_FileClipboard != null) {
            return _FileClipboard!!
        }
        _FileClipboard = ImageVector.Builder(
            name = "FileClipboard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 48f)
                lineToRelative(224f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-112f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveToRelative(176f, 72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineTo(104f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(105.6f, 0f)
                curveToRelative(8.8f, -8.6f, 19f, -15.8f, 30.2f, -21.1f)
                curveToRelative(0.1f, -0.9f, 0.2f, -1.9f, 0.2f, -2.9f)
                close()
                moveTo(448f, 464f)
                lineToRelative(-160f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(101.5f, 0f)
                curveToRelative(4.2f, 0f, 8.3f, 1.7f, 11.3f, 4.7f)
                lineToRelative(58.5f, 58.5f)
                curveToRelative(3f, 3f, 4.7f, 7.1f, 4.7f, 11.3f)
                lineTo(464f, 448f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                close()
                moveTo(224f, 224f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(160f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -165.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineToRelative(-58.5f, -58.5f)
                curveToRelative(-12f, -12f, -28.3f, -18.7f, -45.3f, -18.7f)
                lineTo(288f, 160f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                close()
            }
        }.build()
        return _FileClipboard!!
    }

@Suppress("ObjectPropertyName")
private var _FileClipboard: ImageVector? = null
