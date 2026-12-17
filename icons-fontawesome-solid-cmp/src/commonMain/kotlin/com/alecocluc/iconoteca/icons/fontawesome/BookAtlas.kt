package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookAtlas: ImageVector
    get() {
        if (_BookAtlas != null) {
            return _BookAtlas!!
        }
        _BookAtlas = ImageVector.Builder(
            name = "BookAtlas",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveToRelative(18.6f, -6.6f, 32f, -24.4f, 32f, -45.3f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(96f, 0f)
                curveTo(43f, 0f, 0f, 43f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                close()
                moveTo(64f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(310.6f, 208f)
                lineTo(279f, 208f)
                curveToRelative(-1.4f, 23.1f, -6f, 44.2f, -12.6f, 61.2f)
                curveToRelative(22.7f, -12.5f, 39.4f, -34.8f, 44.2f, -61.2f)
                close()
                moveToRelative(-173.1f, 0f)
                curveToRelative(4.8f, 26.4f, 21.5f, 48.7f, 44.2f, 61.2f)
                curveToRelative(-6.7f, -17f, -11.2f, -38f, -12.6f, -61.2f)
                lineToRelative(-31.6f, 0f)
                close()
                moveToRelative(76.4f, 55f)
                curveToRelative(4.5f, 9.6f, 8.2f, 13.8f, 10.2f, 15.5f)
                curveToRelative(2f, -1.7f, 5.7f, -5.8f, 10.2f, -15.5f)
                curveToRelative(6.2f, -13.4f, 11.1f, -32.5f, 12.7f, -55f)
                lineToRelative(-45.8f, 0f)
                curveToRelative(1.6f, 22.5f, 6.5f, 41.6f, 12.7f, 55f)
                close()
                moveToRelative(-12.7f, -87f)
                lineToRelative(45.8f, 0f)
                curveToRelative(-1.6f, -22.5f, -6.5f, -41.6f, -12.7f, -55f)
                curveToRelative(-4.5f, -9.6f, -8.2f, -13.8f, -10.2f, -15.5f)
                curveToRelative(-2f, 1.7f, -5.7f, 5.8f, -10.2f, 15.5f)
                curveToRelative(-6.2f, 13.4f, -11.1f, 32.5f, -12.7f, 55f)
                close()
                moveToRelative(109.5f, 0f)
                curveToRelative(-4.8f, -26.4f, -21.5f, -48.7f, -44.2f, -61.2f)
                curveToRelative(6.7f, 17f, 11.2f, 38f, 12.6f, 61.2f)
                lineToRelative(31.6f, 0f)
                close()
                moveTo(169f, 176f)
                curveToRelative(1.4f, -23.1f, 6f, -44.2f, 12.6f, -61.2f)
                curveToRelative(-22.7f, 12.5f, -39.4f, 34.8f, -44.2f, 61.2f)
                lineToRelative(31.6f, 0f)
                close()
                moveTo(96f, 192f)
                arcToRelative(128f, 128f, 0f, true, true, 256f, 0f)
                arcToRelative(128f, 128f, 0f, true, true, -256f, 0f)
                close()
            }
        }.build()
        return _BookAtlas!!
    }

@Suppress("ObjectPropertyName")
private var _BookAtlas: ImageVector? = null
