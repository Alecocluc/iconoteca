package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Calculator: ImageVector
    get() {
        if (_Calculator != null) {
            return _Calculator!!
        }
        _Calculator = ImageVector.Builder(
            name = "Calculator",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                close()
                moveTo(96f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(96f, 160f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(16f, 168f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveToRelative(80f, 24f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveToRelative(128f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveTo(88f, 352f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveToRelative(128f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveToRelative(80f, 24f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveTo(64f, 424f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(88f, 448f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(232f, -24f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _Calculator!!
    }

@Suppress("ObjectPropertyName")
private var _Calculator: ImageVector? = null
