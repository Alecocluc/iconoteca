package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ObjectGroup: ImageVector
    get() {
        if (_ObjectGroup != null) {
            return _ObjectGroup!!
        }
        _ObjectGroup = ImageVector.Builder(
            name = "ObjectGroup",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 119.4f)
                curveTo(12.9f, 108.4f, 0f, 87.7f, 0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                curveTo(87.7f, 0f, 108.4f, 12.9f, 119.4f, 32f)
                lineToRelative(337.1f, 0f)
                curveToRelative(11.1f, -19.1f, 31.7f, -32f, 55.4f, -32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 23.7f, -12.9f, 44.4f, -32f, 55.4f)
                lineToRelative(0f, 273.1f)
                curveToRelative(19.1f, 11.1f, 32f, 31.7f, 32f, 55.4f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                curveToRelative(-23.7f, 0f, -44.4f, -12.9f, -55.4f, -32f)
                lineToRelative(-337.1f, 0f)
                curveToRelative(-11.1f, 19.1f, -31.7f, 32f, -55.4f, 32f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -23.7f, 12.9f, -44.4f, 32f, -55.4f)
                lineToRelative(0f, -273.1f)
                close()
                moveToRelative(448f, 0f)
                curveToRelative(-9.7f, -5.6f, -17.8f, -13.7f, -23.4f, -23.4f)
                lineTo(119.4f, 96f)
                curveToRelative(-5.6f, 9.7f, -13.7f, 17.8f, -23.4f, 23.4f)
                lineToRelative(0f, 273.1f)
                curveToRelative(9.7f, 5.6f, 17.8f, 13.7f, 23.4f, 23.4f)
                lineToRelative(337.1f, 0f)
                curveToRelative(5.6f, -9.7f, 13.7f, -17.8f, 23.4f, -23.4f)
                lineToRelative(0f, -273.1f)
                close()
                moveTo(144f, 176f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(112f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-112f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveTo(256f, 320f)
                lineToRelative(32f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-112f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                close()
            }
        }.build()
        return _ObjectGroup!!
    }

@Suppress("ObjectPropertyName")
private var _ObjectGroup: ImageVector? = null
