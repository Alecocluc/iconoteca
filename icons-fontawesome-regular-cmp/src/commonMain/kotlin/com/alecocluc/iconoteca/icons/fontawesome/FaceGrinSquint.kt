package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceGrinSquint: ImageVector
    get() {
        if (_FaceGrinSquint != null) {
            return _FaceGrinSquint!!
        }
        _FaceGrinSquint = ImageVector.Builder(
            name = "FaceGrinSquint",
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
                moveToRelative(-249.6f, -143f)
                curveToRelative(4.5f, -6.8f, 13.3f, -9.2f, 20.6f, -5.5f)
                lineToRelative(79.6f, 40f)
                curveToRelative(5.4f, 2.7f, 8.8f, 8.2f, 8.8f, 14.3f)
                reflectiveCurveToRelative(-3.4f, 11.6f, -8.8f, 14.3f)
                lineToRelative(-79.6f, 40f)
                curveToRelative(-7.3f, 3.6f, -16.1f, 1.3f, -20.6f, -5.5f)
                reflectiveCurveToRelative(-3.1f, -15.9f, 3.1f, -21.1f)
                lineTo(159f, 208f)
                lineTo(125.8f, 180.3f)
                curveToRelative(-6.2f, -5.2f, -7.6f, -14.3f, -3.1f, -21.1f)
                close()
                moveToRelative(263.6f, 21.1f)
                lineTo(353f, 208f)
                lineTo(386.2f, 235.7f)
                curveToRelative(6.2f, 5.2f, 7.6f, 14.3f, 3.1f, 21.1f)
                reflectiveCurveToRelative(-13.3f, 9.2f, -20.6f, 5.5f)
                lineToRelative(-79.6f, -40f)
                curveToRelative(-5.4f, -2.7f, -8.8f, -8.2f, -8.8f, -14.3f)
                reflectiveCurveToRelative(3.4f, -11.6f, 8.8f, -14.3f)
                lineToRelative(79.6f, -40f)
                curveToRelative(7.3f, -3.6f, 16.1f, -1.3f, 20.6f, 5.5f)
                reflectiveCurveToRelative(3.1f, 15.9f, -3.1f, 21.1f)
                close()
            }
        }.build()
        return _FaceGrinSquint!!
    }

@Suppress("ObjectPropertyName")
private var _FaceGrinSquint: ImageVector? = null
