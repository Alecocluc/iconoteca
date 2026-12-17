package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FaceRetouchingOff: ImageVector
    get() {
        if (_FaceRetouchingOff != null) {
            return _FaceRetouchingOff!!
        }
        _FaceRetouchingOff = ImageVector.Builder(
            name = "FaceRetouchingOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-0.46f, 0f, -0.91f, 0.05f, -1.34f, 0.12f)
                curveTo(12.06f, 6.44f, 14.6f, 8f, 17.5f, 8f)
                curveToRelative(0.46f, 0f, 0.91f, -0.05f, 1.34f, -0.12f)
                curveTo(17.44f, 5.56f, 14.9f, 4f, 12f, 4f)
                close()
                moveTo(4.42f, 9.47f)
                curveToRelative(0.67f, -0.38f, 1.28f, -0.86f, 1.81f, -1.41f)
                lineToRelative(-0.72f, -0.72f)
                curveToRelative(-0.46f, 0.65f, -0.83f, 1.36f, -1.09f, 2.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 14.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(17.5f, 10f)
                curveToRelative(0.75f, 0f, 1.47f, -0.09f, 2.17f, -0.24f)
                curveToRelative(0.21f, 0.71f, 0.33f, 1.46f, 0.33f, 2.24f)
                curveToRelative(0f, 1.22f, -0.28f, 2.37f, -0.77f, 3.4f)
                lineToRelative(1.49f, 1.49f)
                arcTo(9.981f, 9.981f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-1.78f, 0f, -3.44f, 0.47f, -4.89f, 1.28f)
                lineToRelative(5.33f, 5.33f)
                curveToRelative(1.49f, 0.88f, 3.21f, 1.39f, 5.06f, 1.39f)
                close()
                moveToRelative(-6.84f, -5.88f)
                curveToRelative(0.43f, -0.07f, 0.88f, -0.12f, 1.34f, -0.12f)
                curveToRelative(2.9f, 0f, 5.44f, 1.56f, 6.84f, 3.88f)
                curveToRelative(-0.43f, 0.07f, -0.88f, 0.12f, -1.34f, 0.12f)
                curveToRelative(-2.9f, 0f, -5.44f, -1.56f, -6.84f, -3.88f)
                close()
                moveToRelative(-8.77f, -0.4f)
                lineToRelative(2.19f, 2.19f)
                arcTo(9.958f, 9.958f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.29f, 0f, 4.4f, -0.78f, 6.09f, -2.08f)
                lineToRelative(2.19f, 2.19f)
                lineToRelative(1.41f, -1.41f)
                lineTo(3.31f, 2.31f)
                lineTo(1.89f, 3.72f)
                close()
                moveToRelative(14.77f, 14.77f)
                arcTo(7.91f, 7.91f, 0f, false, true, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0f, -0.14f)
                arcToRelative(9.946f, 9.946f, 0f, false, false, 3.64f, -2.39f)
                lineToRelative(9.02f, 9.02f)
                close()
                moveTo(5.51f, 7.34f)
                lineToRelative(0.72f, 0.72f)
                curveToRelative(-0.53f, 0.55f, -1.14f, 1.03f, -1.81f, 1.41f)
                curveToRelative(0.26f, -0.77f, 0.63f, -1.48f, 1.09f, -2.13f)
                close()
            }
        }.build()
        return _FaceRetouchingOff!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRetouchingOff: ImageVector? = null
