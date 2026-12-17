package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Dog: ImageVector
    get() {
        if (_Dog != null) {
            return _Dog!!
        }
        _Dog = ImageVector.Builder(
            name = "Dog",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 112f)
                curveToRelative(16.6f, 0f, 30.2f, 12.6f, 31.8f, 28.7f)
                lineToRelative(0.3f, 6.6f)
                curveTo(65.8f, 163.4f, 79.4f, 176f, 96f, 176f)
                lineToRelative(179.1f, 0f)
                lineToRelative(140.9f, 60.4f)
                lineToRelative(0f, 243.6f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -131.3f)
                curveTo(296f, 361f, 268.8f, 368f, 240f, 368f)
                reflectiveCurveToRelative(-56f, -7f, -80f, -19.3f)
                lineTo(160f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -245.6f)
                curveToRelative(-37.3f, -13.2f, -64f, -48.6f, -64f, -90.4f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(355.8f, -32f)
                curveToRelative(7.7f, 0f, 14.9f, 3.6f, 19.6f, 9.8f)
                lineTo(392f, 0f)
                lineTo(444.1f, 0f)
                curveToRelative(12.7f, 0f, 24.9f, 5.1f, 33.9f, 14.1f)
                lineTo(496f, 32f)
                lineTo(552f, 32f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-64f, 0f)
                lineToRelative(-7f, 28f)
                lineToRelative(-124.7f, -53.4f)
                lineToRelative(31.6f, -147.2f)
                curveTo(334.3f, -23.9f, 344.2f, -32f, 355.8f, -32f)
                close()
                moveTo(448f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                close()
            }
        }.build()
        return _Dog!!
    }

@Suppress("ObjectPropertyName")
private var _Dog: ImageVector? = null
