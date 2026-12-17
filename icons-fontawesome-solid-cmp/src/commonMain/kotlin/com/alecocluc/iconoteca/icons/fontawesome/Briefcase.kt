package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Briefcase: ImageVector
    get() {
        if (_Briefcase != null) {
            return _Briefcase!!
        }
        _Briefcase = ImageVector.Builder(
            name = "Briefcase",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 48f)
                lineToRelative(112f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                close()
                moveToRelative(-56f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-80f, 0f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineToRelative(0f, 96f)
                lineToRelative(512f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineTo(200f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                close()
                moveTo(512f, 304f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -112f)
                close()
            }
        }.build()
        return _Briefcase!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase: ImageVector? = null
