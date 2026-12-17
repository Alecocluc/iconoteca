package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FaceRetouchingNatural: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(10.66f, 4.12f)
                curveToRelative(2.55f, 4.23f, 7.03f, 3.87f, 7.18f, 3.86f)
                lineToRelative(-0.57f, -1.25f)
                lineTo(12.4f, 4.5f)
                lineToRelative(0.85f, -0.39f)
                curveTo(12.84f, 4.04f, 12.43f, 4f, 12f, 4f)
                curveToRelative(-0.46f, 0f, -0.91f, 0.05f, -1.34f, 0.12f)
                close()
                moveToRelative(-2.58f, 0.91f)
                arcToRelative(8.046f, 8.046f, 0f, false, false, -3.66f, 4.44f)
                arcToRelative(8.046f, 8.046f, 0f, false, false, 3.66f, -4.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.89f, 10.75f)
                curveToRelative(0.07f, 0.41f, 0.11f, 0.82f, 0.11f, 1.25f)
                curveToRelative(0f, 4.41f, -3.59f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.05f, 0.01f, -0.1f, 0f, -0.14f)
                curveToRelative(2.6f, -0.98f, 4.69f, -2.99f, 5.74f, -5.55f)
                curveToRelative(3.38f, 4.14f, 7.97f, 3.73f, 8.99f, 3.61f)
                lineToRelative(-0.89f, -1.93f)
                curveToRelative(-0.13f, 0.01f, -4.62f, 0.38f, -7.18f, -3.86f)
                curveToRelative(1.01f, -0.16f, 1.71f, -0.15f, 2.59f, -0.01f)
                lineToRelative(2.12f, -0.97f)
                lineToRelative(0.64f, -0.29f)
                arcTo(9.62f, 9.62f, 0f, false, false, 12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                curveToRelative(0f, -1.43f, -0.3f, -2.78f, -0.84f, -4.01f)
                lineToRelative(-1.27f, 2.76f)
                close()
                moveTo(8.08f, 5.03f)
                arcToRelative(8.046f, 8.046f, 0f, false, true, -3.66f, 4.44f)
                arcToRelative(8.046f, 8.046f, 0f, false, true, 3.66f, -4.44f)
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
                moveTo(20.6f, 3.4f)
                lineTo(19.5f, 1f)
                lineToRelative(-1.1f, 2.4f)
                lineTo(16f, 4.5f)
                lineToRelative(2.4f, 1.1f)
                lineTo(19.5f, 8f)
                lineToRelative(1.1f, -2.4f)
                lineTo(23f, 4.5f)
                close()
            }
        }.build()
        return _FaceRetouchingNatural!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRetouchingNatural: ImageVector? = null
