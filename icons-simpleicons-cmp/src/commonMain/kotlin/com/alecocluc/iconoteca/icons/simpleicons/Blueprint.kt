package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Blueprint: ImageVector
    get() {
        if (_Blueprint != null) {
            return _Blueprint!!
        }
        _Blueprint = ImageVector.Builder(
            name = "Blueprint",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.809f, 5.524f)
                lineTo(12.806f, 0.179f)
                lineToRelative(-0.013f, -0.007f)
                lineToRelative(0.078f, -0.045f)
                horizontalLineToRelative(-0.166f)
                arcToRelative(1.282f, 1.282f, 0f, false, false, -1.196f, 0.043f)
                lineToRelative(-0.699f, 0.403f)
                lineToRelative(-8.604f, 4.954f)
                arcToRelative(1.285f, 1.285f, 0f, false, false, -0.644f, 1.113f)
                verticalLineToRelative(10.718f)
                curveToRelative(0f, 0.46f, 0.245f, 0.884f, 0.644f, 1.113f)
                lineToRelative(9.304f, 5.357f)
                curveToRelative(0.402f, 0.232f, 0.898f, 0.228f, 1.297f, -0.009f)
                lineToRelative(9.002f, -5.345f)
                curveToRelative(0.39f, -0.231f, 0.629f, -0.651f, 0.629f, -1.105f)
                verticalLineTo(6.628f)
                curveToRelative(0f, -0.453f, -0.239f, -0.873f, -0.629f, -1.104f)
                close()
                moveToRelative(-19.282f, 0.559f)
                lineTo(11.843f, 0.719f)
                arcToRelative(0.642f, 0.642f, 0f, false, true, 0.636f, 0.012f)
                lineToRelative(9.002f, 5.345f)
                arcToRelative(0.638f, 0.638f, 0f, false, true, 0.207f, 0.203f)
                lineToRelative(-4.543f, 2.555f)
                lineToRelative(-4.498f, -2.7f)
                arcToRelative(0.963f, 0.963f, 0f, false, false, -0.968f, -0.014f)
                lineTo(6.83f, 8.848f)
                lineTo(2.287f, 6.329f)
                arcToRelative(0.644f, 0.644f, 0f, false, true, 0.24f, -0.246f)
                close()
                moveToRelative(14.13f, 8.293f)
                lineToRelative(-4.496f, -2.492f)
                verticalLineTo(6.641f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, 0.155f, 0.045f)
                lineToRelative(4.341f, 2.605f)
                verticalLineToRelative(5.085f)
                close()
                moveToRelative(-4.763f, -1.906f)
                lineToRelative(4.692f, 2.601f)
                lineToRelative(-4.431f, 2.659f)
                lineToRelative(-4.648f, -2.615f)
                arcToRelative(0.317f, 0.317f, 0f, false, true, -0.115f, -0.112f)
                lineToRelative(4.502f, -2.533f)
                close()
                moveToRelative(-0.064f, 10.802f)
                lineToRelative(-9.304f, -5.357f)
                arcToRelative(0.643f, 0.643f, 0f, false, true, -0.322f, -0.557f)
                verticalLineTo(7.018f)
                lineTo(6.7f, 9.51f)
                verticalLineToRelative(5.324f)
                curveToRelative(0f, 0.348f, 0.188f, 0.669f, 0.491f, 0.84f)
                lineToRelative(4.811f, 2.706f)
                lineToRelative(0.157f, 0.088f)
                verticalLineToRelative(4.887f)
                arcToRelative(0.637f, 0.637f, 0f, false, true, -0.329f, -0.083f)
                close()
            }
        }.build()
        return _Blueprint!!
    }

@Suppress("ObjectPropertyName")
private var _Blueprint: ImageVector? = null
