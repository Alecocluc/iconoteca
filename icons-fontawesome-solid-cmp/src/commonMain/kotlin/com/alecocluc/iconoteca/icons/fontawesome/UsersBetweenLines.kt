package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UsersBetweenLines: ImageVector
    get() {
        if (_UsersBetweenLines != null) {
            return _UsersBetweenLines!!
        }
        _UsersBetweenLines = ImageVector.Builder(
            name = "UsersBetweenLines",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 16f)
                lineToRelative(528f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 64f)
                curveTo(10.7f, 64f, 0f, 53.3f, 0f, 40f)
                reflectiveCurveTo(10.7f, 16f, 24f, 16f)
                close()
                moveToRelative(0f, 448f)
                lineToRelative(528f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveTo(392f, 192f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveToRelative(27.2f, 100.4f)
                curveToRelative(9.1f, -2.9f, 18.8f, -4.4f, 28.8f, -4.4f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 10.7f)
                curveToRelative(0f, 11.8f, -9.6f, 21.3f, -21.3f, 21.3f)
                lineToRelative(-78.8f, 0f)
                curveToRelative(2.7f, -7.5f, 4.1f, -15.6f, 4.1f, -24f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -34.1f, -10.6f, -65.7f, -28.8f, -91.6f)
                close()
                moveToRelative(-262.4f, 0f)
                curveTo(138.6f, 318.3f, 128f, 349.9f, 128f, 384f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 8.4f, 1.4f, 16.5f, 4.1f, 24f)
                lineToRelative(-78.8f, 0f)
                curveTo(41.6f, 416f, 32f, 406.4f, 32f, 394.7f)
                lineTo(32f, 384f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(10f, 0f, 19.7f, 1.5f, 28.8f, 4.4f)
                close()
                moveTo(72f, 192f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveToRelative(152f, -16f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveTo(176f, 384f)
                curveToRelative(0f, -61.9f, 50.1f, -112f, 112f, -112f)
                reflectiveCurveToRelative(112f, 50.1f, 112f, 112f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-176f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -8f)
                close()
            }
        }.build()
        return _UsersBetweenLines!!
    }

@Suppress("ObjectPropertyName")
private var _UsersBetweenLines: ImageVector? = null
