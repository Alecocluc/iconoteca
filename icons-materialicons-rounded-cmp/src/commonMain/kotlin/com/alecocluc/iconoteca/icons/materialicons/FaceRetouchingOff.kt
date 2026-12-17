package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FaceRetouchingOff: ImageVector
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
            ) {
                moveTo(7.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(2.6f, 4.43f)
                lineToRelative(1.48f, 1.48f)
                arcToRelative(9.997f, 9.997f, 0f, false, false, -1.98f, 7.55f)
                curveToRelative(0.62f, 4.33f, 4.11f, 7.82f, 8.44f, 8.44f)
                curveToRelative(2.85f, 0.41f, 5.51f, -0.41f, 7.55f, -1.98f)
                lineToRelative(1.48f, 1.48f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.01f, 3.01f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.03f, 0f, 1.42f)
                close()
                moveToRelative(14.06f, 14.06f)
                arcTo(7.91f, 7.91f, 0f, false, true, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0f, -0.14f)
                arcToRelative(9.946f, 9.946f, 0f, false, false, 3.64f, -2.39f)
                lineToRelative(9.02f, 9.02f)
                close()
            }
        }.build()
        return _FaceRetouchingOff!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRetouchingOff: ImageVector? = null
