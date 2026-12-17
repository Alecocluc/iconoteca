package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Wash: ImageVector
    get() {
        if (_Wash != null) {
            return _Wash!!
        }
        _Wash = ImageVector.Builder(
            name = "Wash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 21f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.39f, 0.23f, -0.64f, 0.36f, -0.75f)
                lineTo(7f, 9.87f)
                verticalLineTo(12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(8.5f, -14.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                curveToRelative(0f, -0.4f, 0.43f, -1.22f, 1f, -2.05f)
                curveToRelative(0.57f, 0.83f, 1f, 1.65f, 1f, 2.05f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.75f, 16f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                curveToRelative(0f, -0.67f, -0.53f, -1.2f, -1.18f, -1.24f)
                lineTo(8.87f, 10f)
                lineToRelative(1.48f, -2.6f)
                curveToRelative(0.09f, -0.17f, 0.14f, -0.34f, 0.14f, -0.54f)
                curveToRelative(0f, -0.26f, -0.09f, -0.5f, -0.26f, -0.7f)
                lineTo(9.12f, 5f)
                lineToRelative(-7.18f, 6.8f)
                curveToRelative(-0.6f, 0.56f, -0.94f, 1.35f, -0.94f, 2.17f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(13.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8.75f)
                close()
                moveTo(10f, 21f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.39f, 0.23f, -0.64f, 0.36f, -0.75f)
                lineTo(7f, 9.87f)
                verticalLineTo(12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(3.5f, -12f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.84f, -1.5f, -2.5f, -1.5f, -2.5f)
                reflectiveCurveTo(12f, 6.66f, 12f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(5f, -8f)
                reflectiveCurveTo(16f, 3.83f, 16f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                curveTo(21f, 3.83f, 18.5f, 1f, 18.5f, 1f)
                close()
                moveToRelative(0f, 5.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                curveToRelative(0f, -0.4f, 0.43f, -1.22f, 1f, -2.05f)
                curveToRelative(0.57f, 0.83f, 1f, 1.65f, 1f, 2.05f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
