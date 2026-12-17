package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FaceRetouchingNatural: ImageVector
    get() {
        if (_FaceRetouchingNatural != null) {
            return _FaceRetouchingNatural!!
        }
        _FaceRetouchingNatural = ImageVector.Builder(
            name = "FaceRetouchingNatural",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.01f, 4.05f)
                lineTo(20.6f, 3.4f)
                lineToRelative(-0.65f, -1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineTo(18.4f, 3.4f)
                lineToRelative(-1.41f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.41f, 0.64f)
                lineToRelative(0.65f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.64f, -1.41f)
                lineToRelative(1.41f, -0.65f)
                curveToRelative(0.39f, -0.17f, 0.39f, -0.73f, 0f, -0.9f)
                close()
            }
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
                moveTo(13.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 8.8f)
                curveToRelative(-0.78f, 0f, -1.49f, -0.46f, -1.82f, -1.17f)
                lineToRelative(-0.41f, -0.9f)
                lineToRelative(-0.9f, -0.41f)
                arcTo(2.014f, 2.014f, 0f, false, true, 15.2f, 4.5f)
                curveToRelative(0f, -0.66f, 0.34f, -1.26f, 0.87f, -1.63f)
                curveTo(14.83f, 2.32f, 13.45f, 2f, 12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                curveToRelative(0f, -1.45f, -0.32f, -2.83f, -0.87f, -4.07f)
                curveToRelative(-0.37f, 0.53f, -0.97f, 0.87f, -1.63f, 0.87f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0f, -0.14f)
                curveToRelative(2.6f, -0.98f, 4.69f, -2.99f, 5.74f, -5.55f)
                arcTo(10f, 10f, 0f, false, false, 17.5f, 10f)
                curveToRelative(0.75f, 0f, 1.47f, -0.09f, 2.17f, -0.24f)
                curveToRelative(0.21f, 0.71f, 0.33f, 1.46f, 0.33f, 2.24f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _FaceRetouchingNatural!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRetouchingNatural: ImageVector? = null
