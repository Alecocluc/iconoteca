package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Wash: ImageVector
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
            ) {
                moveTo(18.5f, 8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21f, 5.5f)
                curveTo(21f, 3.83f, 18.5f, 1f, 18.5f, 1f)
                reflectiveCurveTo(16f, 3.83f, 16f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 8f)
                close()
                moveToRelative(-5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.84f, -1.5f, -2.5f, -1.5f, -2.5f)
                reflectiveCurveTo(12f, 6.66f, 12f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveTo(9.12f, 5f)
                lineToRelative(-7.18f, 6.79f)
                curveToRelative(-0.6f, 0.56f, -0.94f, 1.35f, -0.94f, 2.18f)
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
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineTo(8.86f)
                curveToRelative(0.64f, -1.11f, 1.48f, -2.58f, 1.49f, -2.61f)
                arcToRelative(1.065f, 1.065f, 0f, false, false, -0.12f, -1.23f)
                curveTo(10.22f, 6.12f, 9.12f, 5f, 9.12f, 5f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
