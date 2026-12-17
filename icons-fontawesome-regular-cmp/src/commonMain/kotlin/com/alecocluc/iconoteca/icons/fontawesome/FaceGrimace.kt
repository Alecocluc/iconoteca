package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceGrimace: ImageVector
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
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, -416f)
                close()
                moveTo(512f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                close()
                moveTo(152f, 352f)
                curveToRelative(0f, 11.9f, 8.6f, 21.8f, 20f, 23.7f)
                lineToRelative(0f, -47.3f)
                curveToRelative(-11.4f, 1.9f, -20f, 11.8f, -20f, 23.7f)
                close()
                moveToRelative(84f, 24f)
                lineToRelative(0f, -48f)
                lineToRelative(-24f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(24f, 0f)
                close()
                moveToRelative(64f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-24f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(24f, 0f)
                close()
                moveToRelative(40f, -0.3f)
                curveToRelative(11.4f, -1.9f, 20f, -11.8f, 20f, -23.7f)
                reflectiveCurveToRelative(-8.6f, -21.8f, -20f, -23.7f)
                lineToRelative(0f, 47.3f)
                close()
                moveTo(176f, 288f)
                lineToRelative(160f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                lineToRelative(-160f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(128f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _FaceGrimace!!
    }

@Suppress("ObjectPropertyName")
private var _FaceGrimace: ImageVector? = null
