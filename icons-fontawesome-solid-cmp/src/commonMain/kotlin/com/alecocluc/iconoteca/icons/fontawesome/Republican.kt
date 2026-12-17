package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Republican: ImageVector
    get() {
        if (_Republican != null) {
            return _Republican!!
        }
        _Republican = ImageVector.Builder(
            name = "Republican",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 192f)
                curveTo(0f, 103.6f, 71.6f, 32f, 160f, 32f)
                lineToRelative(224f, 0f)
                curveToRelative(88.4f, 0f, 160f, 71.6f, 160f, 160f)
                lineToRelative(0f, 64f)
                lineToRelative(-544f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(152f, -32f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveToRelative(232f, 24f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveTo(280f, 160f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(128f, 288f)
                lineToRelative(416f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                reflectiveCurveToRelative(-80f, -35.8f, -80f, -80f)
                lineToRelative(0f, -48f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -160f)
                lineToRelative(128f, 0f)
                close()
            }
        }.build()
        return _Republican!!
    }

@Suppress("ObjectPropertyName")
private var _Republican: ImageVector? = null
