package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DinnerDining: ImageVector
    get() {
        if (_DinnerDining != null) {
            return _DinnerDining!!
        }
        _DinnerDining = ImageVector.Builder(
            name = "DinnerDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.85f, 19.85f)
                lineToRelative(1f, 1f)
                curveToRelative(0.1f, 0.1f, 0.22f, 0.15f, 0.36f, 0.15f)
                horizontalLineTo(19.8f)
                curveToRelative(0.13f, 0f, 0.26f, -0.05f, 0.35f, -0.15f)
                lineToRelative(1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.85f)
                horizontalLineTo(3.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, 0.85f)
                close()
                moveTo(3f, 18f)
                horizontalLineToRelative(16.97f)
                curveToRelative(0.29f, -3.26f, -2.28f, -6f, -5.48f, -6f)
                curveToRelative(-2.35f, 0f, -4.35f, 1.48f, -5.14f, 3.55f)
                curveToRelative(-0.41f, -0.23f, -0.87f, -0.38f, -1.35f, -0.47f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.75f)
                curveTo(10.99f, 9f, 12f, 7.99f, 12f, 6.75f)
                horizontalLineToRelative(8.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineTo(12f)
                curveTo(12f, 4.01f, 10.99f, 3f, 9.75f, 3f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.39f)
                curveToRelative(-0.44f, 0.46f, -0.78f, 1f, -1f, 1.61f)
                close()
                moveTo(8f, 4.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.25f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(5.5f, 4.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.25f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(5.5f, 9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.06f)
                curveToRelative(-0.35f, 0.06f, -0.68f, 0.17f, -1f, 0.3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _DinnerDining!!
    }

@Suppress("ObjectPropertyName")
private var _DinnerDining: ImageVector? = null
