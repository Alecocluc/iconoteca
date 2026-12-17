package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseWarning20: ImageVector
    get() {
        if (_DatabaseWarning20 != null) {
            return _DatabaseWarning20!!
        }
        _DatabaseWarning20 = ImageVector.Builder(
            name = "DatabaseWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                curveToRelative(0f, 1.66f, -2.69f, 3f, -6f, 3f)
                reflectiveCurveTo(4f, 6.66f, 4f, 5f)
                reflectiveCurveToRelative(2.69f, -3f, 6f, -3f)
                reflectiveCurveToRelative(6f, 1.34f, 6f, 3f)
                close()
                moveToRelative(-1.31f, 3.02f)
                lineToRelative(0.31f, -0.17f)
                verticalLineToRelative(0.21f)
                curveToRelative(-0.53f, 0.14f, -1f, 0.48f, -1.29f, 1.05f)
                lineToRelative(-3.5f, 7f)
                curveToRelative(-0.31f, 0.64f, -0.25f, 1.34f, 0.06f, 1.89f)
                horizontalLineTo(10f)
                curveToRelative(-3.31f, 0f, -6f, -1.34f, -6f, -3f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
                moveToRelative(-0.09f, 1.53f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 12f, 18f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(16f, 11.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _DatabaseWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseWarning20: ImageVector? = null
