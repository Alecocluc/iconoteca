package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MoveDown: ImageVector
    get() {
        if (_MoveDown != null) {
            return _MoveDown!!
        }
        _MoveDown = ImageVector.Builder(
            name = "MoveDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.01f, 10.72f)
                arcToRelative(4.985f, 4.985f, 0f, false, false, 4.07f, 5.18f)
                lineToRelative(-0.79f, -0.79f)
                arcTo(0.996f, 0.996f, 0f, true, true, 7.7f, 13.7f)
                lineToRelative(2.59f, 2.59f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-2.58f, 2.6f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(0.88f, -0.88f)
                verticalLineToRelative(-0.06f)
                arcToRelative(6.995f, 6.995f, 0f, false, true, -6.15f, -7.47f)
                curveTo(1.29f, 6.78f, 4.55f, 4f, 8.26f, 4f)
                horizontalLineTo(10f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(8.22f)
                curveToRelative(-2.7f, 0f, -5.07f, 2.04f, -5.21f, 4.72f)
                close()
                moveTo(15f, 11f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(5f, -2f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _MoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoveDown: ImageVector? = null
