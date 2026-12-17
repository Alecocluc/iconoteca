package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RepeatOn: ImageVector
    get() {
        if (_RepeatOn != null) {
            return _RepeatOn!!
        }
        _RepeatOn = ImageVector.Builder(
            name = "RepeatOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, 17f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, 0.36f)
                lineToRelative(-2.79f, -2.79f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.31f, -0.32f, 0.85f, -0.1f, 0.85f, 0.35f)
                verticalLineTo(17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1.64f, -11.65f)
                lineToRelative(-2.79f, 2.79f)
                curveToRelative(-0.31f, 0.32f, -0.85f, 0.1f, -0.85f, -0.35f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(11f)
                verticalLineTo(3.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, -0.36f)
                lineToRelative(2.79f, 2.79f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                close()
            }
        }.build()
        return _RepeatOn!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOn: ImageVector? = null
