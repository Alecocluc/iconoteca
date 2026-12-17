package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FaceRetouchingNatural: ImageVector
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
                moveTo(7.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.85f, 10.59f)
                curveTo(20.79f, 15.4f, 17.01f, 20f, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -0.39f, 3.87f, -1.12f, 5.74f, -5.69f)
                curveToRelative(3.42f, 4.19f, 8.07f, 3.73f, 9.09f, 3.59f)
                lineToRelative(-1.48f, -3.25f)
                lineToRelative(-4.72f, -2.15f)
                lineToRelative(3.5f, -1.59f)
                curveTo(9.51f, -0.14f, 2f, 4.77f, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(7.21f, 0f, 12.12f, -7.45f, 9.1f, -14.13f)
                lineToRelative(-1.25f, 2.72f)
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
                moveTo(20.6f, 5.6f)
                lineTo(19.5f, 8f)
                lineToRelative(-1.1f, -2.4f)
                lineTo(16f, 4.5f)
                lineToRelative(2.4f, -1.1f)
                lineTo(19.5f, 1f)
                lineToRelative(1.1f, 2.4f)
                lineTo(23f, 4.5f)
                lineToRelative(-2.4f, 1.1f)
                close()
            }
        }.build()
        return _FaceRetouchingNatural!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRetouchingNatural: ImageVector? = null
