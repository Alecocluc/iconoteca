package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TheaterComedy: ImageVector
    get() {
        if (_TheaterComedy != null) {
            return _TheaterComedy!!
        }
        _TheaterComedy = ImageVector.Builder(
            name = "TheaterComedy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.99f, 9f)
                curveToRelative(-1.38f, 0f, -2.5f, 0.84f, -2.5f, 1.88f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, -1.04f, -1.12f, -1.88f, -2.5f, -1.88f)
                close()
                moveTo(1f, 16f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                verticalLineTo(9f)
                horizontalLineTo(1f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(2f, -5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 2.21f, -1.79f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.79f, -4f, -4f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 2.21f, -1.79f, 4f, -4f, 4f)
                curveToRelative(-0.95f, 0f, -1.81f, -0.35f, -2.5f, -0.9f)
                verticalLineToRelative(2.35f)
                curveToRelative(0.76f, 0.35f, 1.61f, 0.55f, 2.5f, 0.55f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                verticalLineTo(2f)
                horizontalLineTo(11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 13.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 17.88f)
                curveToRelative(1.38f, 0f, 2.5f, -0.84f, 2.5f, -1.88f)
                horizontalLineToRelative(-5f)
                curveToRelative(0f, 1.04f, 1.12f, 1.88f, 2.5f, 1.88f)
                close()
            }
        }.build()
        return _TheaterComedy!!
    }

@Suppress("ObjectPropertyName")
private var _TheaterComedy: ImageVector? = null
