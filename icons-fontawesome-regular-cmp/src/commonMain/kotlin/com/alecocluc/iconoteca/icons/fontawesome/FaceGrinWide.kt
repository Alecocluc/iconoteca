package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceGrinWide: ImageVector
    get() {
        if (_FaceGrinWide != null) {
            return _FaceGrinWide!!
        }
        _FaceGrinWide = ImageVector.Builder(
            name = "FaceGrinWide",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(372.2f, 46.3f)
                curveToRelative(11.8f, -3.6f, 23.7f, 6.1f, 19.6f, 17.8f)
                curveToRelative(-19.8f, 55.9f, -73.1f, 96f, -135.8f, 96f)
                curveToRelative(-62.7f, 0f, -116f, -40f, -135.8f, -95.9f)
                curveToRelative(-4.1f, -11.6f, 7.8f, -21.4f, 19.6f, -17.8f)
                curveToRelative(34.7f, 10.6f, 74.2f, 16.5f, 116.1f, 16.5f)
                curveToRelative(42f, 0f, 81.5f, -6f, 116.3f, -16.6f)
                close()
                moveTo(224f, 192f)
                curveToRelative(0f, 35.3f, -14.3f, 64f, -32f, 64f)
                reflectiveCurveToRelative(-32f, -28.7f, -32f, -64f)
                reflectiveCurveToRelative(14.3f, -64f, 32f, -64f)
                reflectiveCurveToRelative(32f, 28.7f, 32f, 64f)
                close()
                moveToRelative(96f, 64f)
                curveToRelative(-17.7f, 0f, -32f, -28.7f, -32f, -64f)
                reflectiveCurveToRelative(14.3f, -64f, 32f, -64f)
                reflectiveCurveToRelative(32f, 28.7f, 32f, 64f)
                reflectiveCurveToRelative(-14.3f, 64f, -32f, 64f)
                close()
            }
        }.build()
        return _FaceGrinWide!!
    }

@Suppress("ObjectPropertyName")
private var _FaceGrinWide: ImageVector? = null
