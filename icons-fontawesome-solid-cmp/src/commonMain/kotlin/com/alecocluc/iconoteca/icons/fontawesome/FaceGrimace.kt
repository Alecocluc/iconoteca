package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceGrimace: ImageVector
    get() {
        if (_FaceGrimace != null) {
            return _FaceGrimace!!
        }
        _FaceGrimace = ImageVector.Builder(
            name = "FaceGrimace",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(400f, 352f)
                curveToRelative(0f, 25.2f, -19.4f, 45.8f, -44f, 47.8f)
                lineToRelative(0f, -95.7f)
                curveToRelative(24.6f, 2f, 44f, 22.7f, 44f, 47.8f)
                close()
                moveTo(276f, 304f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, -96f)
                close()
                moveToRelative(-80f, 96f)
                lineToRelative(0f, -96f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-40f, 0f)
                close()
                moveToRelative(-40f, -95.8f)
                lineToRelative(0f, 95.7f)
                curveToRelative(-24.6f, -2f, -44f, -22.7f, -44f, -47.8f)
                reflectiveCurveToRelative(19.4f, -45.8f, 44f, -47.8f)
                close()
                moveTo(144f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(192f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FaceGrimace!!
    }

@Suppress("ObjectPropertyName")
private var _FaceGrimace: ImageVector? = null
