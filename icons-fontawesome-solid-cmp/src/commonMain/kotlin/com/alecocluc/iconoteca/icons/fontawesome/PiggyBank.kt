package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PiggyBank: ImageVector
    get() {
        if (_PiggyBank != null) {
            return _PiggyBank!!
        }
        _PiggyBank = ImageVector.Builder(
            name = "PiggyBank",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -32f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
                moveTo(48f, 304f)
                curveToRelative(0f, -70.1f, 47f, -131.4f, 117.1f, -164.9f)
                curveToRelative(25.3f, 41.3f, 70.9f, 68.9f, 122.9f, 68.9f)
                curveToRelative(55.7f, 0f, 104.1f, -31.7f, 128f, -78f)
                curveToRelative(15.8f, -11.3f, 35.1f, -18f, 56f, -18f)
                lineToRelative(19.5f, 0f)
                curveToRelative(10.4f, 0f, 18f, 9.8f, 15.5f, 19.9f)
                lineToRelative(-17.1f, 68.3f)
                curveToRelative(9.9f, 12.4f, 18.2f, 25.7f, 24.4f, 39.8f)
                lineToRelative(21.7f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-40f, 0f)
                curveToRelative(-16.5f, 22f, -38.5f, 39.6f, -64f, 50.7f)
                lineToRelative(0f, 29.3f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-33f, 0f)
                curveToRelative(-14.3f, 0f, -26.8f, -9.5f, -30.8f, -23.2f)
                lineToRelative(-7.1f, -24.8f)
                lineToRelative(-82.3f, 0f)
                lineToRelative(-7.1f, 24.8f)
                curveTo(235.8f, 502.5f, 223.3f, 512f, 209f, 512f)
                lineToRelative(-33f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -29.3f)
                curveTo(87.5f, 426f, 48f, 369.6f, 48f, 304f)
                close()
                moveToRelative(376f, 16f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
