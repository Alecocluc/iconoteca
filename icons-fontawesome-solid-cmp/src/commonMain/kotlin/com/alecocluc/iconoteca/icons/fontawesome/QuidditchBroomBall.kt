package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.QuidditchBroomBall: ImageVector
    get() {
        if (_QuidditchBroomBall != null) {
            return _QuidditchBroomBall!!
        }
        _QuidditchBroomBall = ImageVector.Builder(
            name = "QuidditchBroomBall",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496f, 544f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                close()
                moveTo(106.8f, 277.2f)
                curveToRelative(30.6f, -30.6f, 73.1f, -45.9f, 115.8f, -42.2f)
                lineTo(341f, 353.3f)
                curveToRelative(3.7f, 42.8f, -11.6f, 85.2f, -42.2f, 115.9f)
                curveToRelative(-27.4f, 27.4f, -64.6f, 42.8f, -103.3f, 42.8f)
                lineTo(22.1f, 512f)
                curveToRelative(-12.2f, 0f, -22.1f, -9.9f, -22.1f, -22.1f)
                curveToRelative(0f, -6.3f, 2.7f, -12.3f, 7.3f, -16.5f)
                lineTo(133.7f, 359.7f)
                curveToRelative(4.2f, -3.7f, -0.4f, -10.4f, -5.4f, -7.9f)
                lineTo(77.2f, 377.4f)
                curveToRelative(-6.1f, 3f, -13.2f, -1.4f, -13.2f, -8.2f)
                curveToRelative(0f, -31.5f, 12.5f, -61.8f, 34.8f, -84f)
                lineToRelative(8f, -8f)
                close()
                moveToRelative(417f, -270f)
                curveToRelative(12.6f, -10.3f, 31.1f, -9.5f, 42.8f, 2.2f)
                reflectiveCurveToRelative(12.4f, 30.2f, 2.2f, 42.8f)
                lineToRelative(-2.2f, 2.4f)
                lineToRelative(-192f, 192f)
                lineToRelative(34.8f, 34.7f)
                curveToRelative(4.2f, 4.2f, 6.6f, 10f, 6.6f, 16f)
                curveToRelative(0f, 12.5f, -10.1f, 22.6f, -22.6f, 22.6f)
                lineToRelative(-29.1f, 0f)
                lineToRelative(-108.3f, -108.3f)
                lineToRelative(0f, -29.1f)
                curveToRelative(0f, -12.5f, 10.1f, -22.6f, 22.6f, -22.6f)
                curveToRelative(6f, 0f, 11.8f, 2.4f, 16f, 6.6f)
                lineToRelative(34.8f, 34.7f)
                lineToRelative(192f, -192f)
                lineToRelative(2.4f, -2.2f)
                close()
            }
        }.build()
        return _QuidditchBroomBall!!
    }

@Suppress("ObjectPropertyName")
private var _QuidditchBroomBall: ImageVector? = null
