package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NonBinary: ImageVector
    get() {
        if (_NonBinary != null) {
            return _NonBinary!!
        }
        _NonBinary = ImageVector.Builder(
            name = "NonBinary",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 544f)
                curveToRelative(-97.2f, 0f, -176f, -78.8f, -176f, -176f)
                curveToRelative(0f, -86.3f, 62.1f, -158f, 144f, -173f)
                lineToRelative(0f, -47.2f)
                lineToRelative(-49.7f, 24.8f)
                lineToRelative(-3f, 1.3f)
                curveToRelative(-15.2f, 5.7f, -32.5f, -0.8f, -39.9f, -15.7f)
                curveToRelative(-7.4f, -14.8f, -2.2f, -32.6f, 11.5f, -41.3f)
                lineToRelative(2.8f, -1.6f)
                lineToRelative(38.8f, -19.4f)
                lineToRelative(-38.8f, -19.4f)
                curveToRelative(-15.8f, -7.9f, -22.2f, -27.1f, -14.3f, -42.9f)
                curveToRelative(7.4f, -14.8f, 24.8f, -21.4f, 40f, -15.6f)
                lineToRelative(3f, 1.3f)
                lineToRelative(49.7f, 24.8f)
                lineToRelative(0f, -44.2f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 44.2f)
                lineToRelative(49.7f, -24.8f)
                lineToRelative(3f, -1.3f)
                curveToRelative(15.2f, -5.8f, 32.5f, 0.8f, 39.9f, 15.6f)
                reflectiveCurveToRelative(2.2f, 32.7f, -11.5f, 41.3f)
                lineToRelative(-2.8f, 1.6f)
                lineToRelative(-38.7f, 19.4f)
                lineToRelative(38.7f, 19.3f)
                curveToRelative(15.8f, 7.9f, 22.2f, 27.1f, 14.3f, 42.9f)
                curveToRelative(-7.4f, 14.8f, -24.7f, 21.4f, -39.9f, 15.6f)
                lineToRelative(-3f, -1.3f)
                lineToRelative(-49.7f, -24.8f)
                lineToRelative(0f, 47.2f)
                curveToRelative(81.9f, 15.1f, 144f, 86.8f, 144f, 173f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
            }
        }.build()
        return _NonBinary!!
    }

@Suppress("ObjectPropertyName")
private var _NonBinary: ImageVector? = null
