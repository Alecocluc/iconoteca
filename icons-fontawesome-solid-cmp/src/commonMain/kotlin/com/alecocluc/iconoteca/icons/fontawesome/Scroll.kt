package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Scroll: ImageVector
    get() {
        if (_Scroll != null) {
            return _Scroll!!
        }
        _Scroll = ImageVector.Builder(
            name = "Scroll",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 112f)
                curveTo(0f, 70.5f, 31.6f, 36.4f, 72f, 32.4f)
                lineToRelative(0f, -0.4f)
                lineToRelative(280f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 176f)
                lineToRelative(-176f, 0f)
                curveToRelative(-39.8f, 0f, -72f, 32.2f, -72f, 72f)
                lineToRelative(0f, 60f)
                curveToRelative(0f, 24.3f, -19.7f, 44f, -44f, 44f)
                reflectiveCurveToRelative(-44f, -19.7f, -44f, -44f)
                lineToRelative(0f, -228f)
                lineToRelative(-64f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -48f)
                close()
                moveTo(236.8f, 480f)
                curveToRelative(7.1f, -13.1f, 11.2f, -28.1f, 11.2f, -44f)
                lineToRelative(0f, -60f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(248f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-227.2f, 0f)
                close()
                moveTo(80f, 80f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 48f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
