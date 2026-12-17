package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Htc: ImageVector
    get() {
        if (_Htc != null) {
            return _Htc!!
        }
        _Htc = ImageVector.Builder(
            name = "Htc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 14.75f)
                horizontalLineToRelative(-2.8f)
                curveToRelative(-0.7f, -0.05f, -1.15f, -0.5f, -1.2f, -1.15f)
                verticalLineToRelative(-1.15f)
                curveToRelative(0.05f, -0.65f, 0.6f, -1.25f, 1.2f, -1.25f)
                horizontalLineTo(24f)
                verticalLineTo(9.95f)
                horizontalLineToRelative(-4.85f)
                curveToRelative(-0.65f, 0.05f, -1.25f, 0.25f, -1.7f, 0.7f)
                curveToRelative(-0.4f, 0.4f, -0.65f, 1.1f, -0.7f, 1.75f)
                curveToRelative(0f, 0.35f, -0.05f, 0.85f, 0f, 1.15f)
                curveToRelative(0.05f, 0.75f, 0.3f, 1.3f, 0.7f, 1.7f)
                curveToRelative(0.4f, 0.45f, 1.05f, 0.7f, 1.7f, 0.7f)
                horizontalLineTo(24f)
                verticalLineTo(14.7f)
                curveToRelative(0f, 0.05f, -1.3f, 0.05f, -2f, 0.05f)
                moveTo(8.5f, 10f)
                verticalLineToRelative(1.25f)
                horizontalLineToRelative(2.95f)
                verticalLineToRelative(4.7f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-4.7f)
                horizontalLineToRelative(2.95f)
                verticalLineTo(10f)
                close()
                moveToRelative(-1.3f, 2.35f)
                curveToRelative(0f, -0.65f, -0.25f, -1.25f, -0.7f, -1.7f)
                curveToRelative(-0.5f, -0.5f, -1.2f, -0.7f, -1.7f, -0.7f)
                horizontalLineTo(2.35f)
                curveToRelative(-0.55f, 0f, -0.95f, 0.2f, -1.15f, 0.35f)
                verticalLineTo(8f)
                horizontalLineTo(0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-3.6f)
                curveToRelative(0.05f, -0.65f, 0.55f, -1.15f, 1.15f, -1.2f)
                curveToRelative(0.5f, -0.05f, 1.95f, -0.05f, 2.4f, 0f)
                curveToRelative(0.65f, 0.05f, 1.1f, 0.55f, 1.15f, 1.2f)
                verticalLineTo(16f)
                horizontalLineTo(7.2f)
                close()
            }
        }.build()
        return _Htc!!
    }

@Suppress("ObjectPropertyName")
private var _Htc: ImageVector? = null
