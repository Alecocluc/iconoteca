package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Biotech: ImageVector
    get() {
        if (_Biotech != null) {
            return _Biotech!!
        }
        _Biotech = ImageVector.Builder(
            name = "Biotech",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(11.925f, 4.861f)
                lineToRelative(0.94f, -0.342f)
                lineToRelative(1.71f, 4.699f)
                lineToRelative(-0.94f, 0.342f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.5f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 19f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, 1.47f, -2.57f)
                curveToRelative(0.41f, 0.59f, 1.06f, 1f, 1.83f, 1.06f)
                curveToRelative(0.7f, 0.06f, 1.36f, -0.19f, 1.85f, -0.62f)
                lineToRelative(0.59f, 1.61f)
                lineToRelative(0.94f, -0.34f)
                lineToRelative(0.34f, 0.94f)
                lineToRelative(1.88f, -0.68f)
                lineToRelative(-0.34f, -0.94f)
                lineToRelative(0.94f, -0.34f)
                lineToRelative(-2.74f, -7.52f)
                lineToRelative(-0.94f, 0.34f)
                lineToRelative(-0.34f, -0.94f)
                lineToRelative(-1.88f, 0.68f)
                lineToRelative(0.34f, 0.94f)
                lineToRelative(-0.94f, 0.35f)
                lineToRelative(0.56f, 1.55f)
                curveToRelative(-1.17f, -0.04f, -2.19f, 0.75f, -2.48f, 1.86f)
                arcTo(5.01f, 5.01f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(5.86f, -14.48f)
                lineToRelative(1.71f, 4.7f)
                lineToRelative(-0.94f, 0.34f)
                lineToRelative(-1.71f, -4.7f)
                lineToRelative(0.94f, -0.34f)
                close()
                moveTo(10.5f, 7f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _Biotech!!
    }

@Suppress("ObjectPropertyName")
private var _Biotech: ImageVector? = null
